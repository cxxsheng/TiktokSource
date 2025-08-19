package com.sina.weibo.sdk.share;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.sina.weibo.sdk.WbSdk;
import com.sina.weibo.sdk.WeiboAppManager;
import com.sina.weibo.sdk.api.VideoSourceObject;
import com.sina.weibo.sdk.api.WeiboMultiMessage;
import com.sina.weibo.sdk.auth.WbAppInfo;
import com.sina.weibo.sdk.utils.FileUtils;
import com.sina.weibo.sdk.utils.ImageUtils;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class CopyResourceTask extends PthreadAsyncTask<WeiboMultiMessage, Object, TransResourceResult> {
    public TransResourceCallback mCallback;
    public WeakReference<Context> mReference;

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(TransResourceResult transResourceResult) {
        super.onPostExecute((CopyResourceTask) transResourceResult);
        TransResourceCallback transResourceCallback = this.mCallback;
        if (transResourceCallback != null) {
            transResourceCallback.onTransFinish(transResourceResult);
        }
    }

    @Override // android.os.AsyncTask
    public TransResourceResult doInBackground(WeiboMultiMessage... weiboMultiMessageArr) throws Throwable {
        Uri uri;
        Context context = this.mReference.get();
        if (context == null) {
            return null;
        }
        WeiboMultiMessage weiboMultiMessage = weiboMultiMessageArr[0];
        TransResourceResult transResourceResult = new TransResourceResult();
        try {
            if (WbSdk.isWbInstall(context)) {
                WbAppInfo wbAppInfoQueryWbInfoInternal = WeiboAppManager.queryWbInfoInternal(context);
                if (wbAppInfoQueryWbInfoInternal != null && wbAppInfoQueryWbInfoInternal.getSupportVersion() >= 10772) {
                    if (weiboMultiMessage.imageObject != null && weiboMultiMessage.multiImageObject != null) {
                        weiboMultiMessage.imageObject = null;
                    }
                    if (weiboMultiMessage.videoSourceObject != null && (weiboMultiMessage.multiImageObject != null || weiboMultiMessage.imageObject != null)) {
                        weiboMultiMessage.multiImageObject = null;
                        weiboMultiMessage.imageObject = null;
                    }
                } else {
                    weiboMultiMessage.multiImageObject = null;
                    weiboMultiMessage.videoSourceObject = null;
                }
                if (weiboMultiMessage.multiImageObject != null) {
                    ArrayList<Uri> arrayList = new ArrayList<>();
                    Iterator<Uri> it = weiboMultiMessage.multiImageObject.getImageList().iterator();
                    while (it.hasNext()) {
                        Uri next = it.next();
                        if (next != null && FileUtils.isImageFile(context, next)) {
                            String strCopyFileToWeiboTem = ShareUtils.copyFileToWeiboTem(context, next, 1);
                            if (!TextUtils.isEmpty(strCopyFileToWeiboTem)) {
                                arrayList.add(Uri.fromFile(new File(strCopyFileToWeiboTem)));
                            }
                        }
                    }
                    weiboMultiMessage.multiImageObject.setImageList(arrayList);
                }
                VideoSourceObject videoSourceObject = weiboMultiMessage.videoSourceObject;
                if (videoSourceObject != null && (uri = videoSourceObject.videoPath) != null && FileUtils.isVideoFile(context, uri)) {
                    String strCopyFileToWeiboTem2 = ShareUtils.copyFileToWeiboTem(context, uri, 0);
                    weiboMultiMessage.videoSourceObject.videoPath = Uri.fromFile(new File(strCopyFileToWeiboTem2));
                    weiboMultiMessage.videoSourceObject.during = ImageUtils.getVideoDuring(strCopyFileToWeiboTem2);
                }
            }
            transResourceResult.message = weiboMultiMessage;
            transResourceResult.transDone = true;
            return transResourceResult;
        } catch (Exception unused) {
            transResourceResult.transDone = false;
            return transResourceResult;
        }
    }

    public CopyResourceTask(Context context, TransResourceCallback transResourceCallback) {
        this.mReference = new WeakReference<>(context);
        this.mCallback = transResourceCallback;
    }
}
