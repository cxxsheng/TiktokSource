package com.ss.android.newmedia.app;

import X.C0WHL;
import X.C1261570ipE;
import X.C2355191H1e;
import X.C2355201H1f;
import X.C2355241H1j;
import X.C2355251H1k;
import X.C2355261H1l;
import X.C2355281H1n;
import X.C818860VxZ;
import X.InterfaceC1277660jFB;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.uikit.viewpager.ImageViewTouchViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.image.BaseImageManager;
import com.ss.android.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.ArrayList;
import java.util.List;
import pl.droidsonroids.gif.GifDrawable;

/* loaded from: classes48.dex */
public class LargeImageDialog extends Dialog implements InterfaceC1277660jFB<String>, WeakHandler.IHandler {
    public C2355191H1e mAdapter;
    public C2355261H1l<String, Bitmap> mCache;
    public final View.OnClickListener mCloseListener;
    public final Context mContext;
    public View mDownloadView;
    public final boolean mFitToScreen;
    public final WeakHandler mHandler;
    public C2355251H1k mImageLoader;
    public final BaseImageManager mImageMgr;
    public int mLastIndex;
    public final List<ImageInfo> mList;
    public TextView mPageNumber;
    public int mPendingIndex;
    public C0WHL mPopupToast;
    public boolean mShowPageNumber;
    public final List<ImageInfo> mThumbImageInfoList;
    public C2355241H1j mThumbImageLoader;
    public ImageViewTouchViewPager mViewPager;

    public void com_ss_android_newmedia_app_LargeImageDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_newmedia_app_LargeImageDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_newmedia_app_LargeImageDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_newmedia_app_LargeImageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_newmedia_app_LargeImageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_newmedia_app_LargeImageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void reload() {
    }

    public void setImageLoader(C2355251H1k c2355251H1k) {
    }

    public void setThumbImageLoader(C2355241H1j c2355241H1j) {
    }

    public void saveImage() {
        ImageViewTouchViewPager imageViewTouchViewPager = this.mViewPager;
        if (imageViewTouchViewPager == null) {
            return;
        }
        ImageInfo imageInfoLJJI = this.mAdapter.LJJI(imageViewTouchViewPager.getCurrentItem());
        if (imageInfoLJJI == null) {
            return;
        }
        String str = imageInfoLJJI.mUri;
        if (StringUtils.isEmpty(str)) {
            return;
        }
        this.mImageMgr.saveCacheToSdcard(this.mContext, DigestUtils.md5Hex(str), str);
    }

    public void com_ss_android_newmedia_app_LargeImageDialog__onStop$___twin___() {
        C2355201H1f c2355201H1f;
        ImageInfo imageInfo;
        super.onStop();
        if (this.mViewPager == null) {
            return;
        }
        this.mList.clear();
        this.mAdapter.LJJIII(this.mList);
        this.mAdapter.notifyDataSetChanged();
        int childCount = this.mViewPager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mViewPager, i).getTag();
            if ((tag instanceof C2355201H1f) && (c2355201H1f = (C2355201H1f) tag) != null && (imageInfo = c2355201H1f.LIZ) != null && imageInfo.mUri != null) {
                c2355201H1f.LJFF.clear();
            }
        }
    }

    public void refreshData() throws Resources.NotFoundException {
        if (this.mViewPager == null) {
            return;
        }
        this.mAdapter.LJJIII(null);
        this.mAdapter.notifyDataSetChanged();
        this.mAdapter.LJJIII(this.mList);
        this.mAdapter.notifyDataSetChanged();
        int count = this.mAdapter.getCount();
        int i = this.mPendingIndex;
        if (i >= 0 && i < count) {
            this.mViewPager.setCurrentItem(i, false);
        }
        updatePageNumber(this.mViewPager.getCurrentItem());
        this.mPendingIndex = -1;
        if (count > 0) {
            this.mDownloadView.setVisibility(0);
        } else {
            this.mDownloadView.setVisibility(8);
        }
    }

    public void setCache(C2355261H1l<String, Bitmap> c2355261H1l) {
        this.mCache = c2355261H1l;
    }

    public void setShowPageNumber(boolean z) {
        this.mShowPageNumber = z;
    }

    public void onEvent(String str) {
        MobClickCombiner.onEvent(this.mContext, "image", str);
    }

    public void retry(C2355201H1f c2355201H1f) {
        C2355191H1e c2355191H1e = this.mAdapter;
        if (c2355191H1e != null) {
            c2355191H1e.LJJ(c2355201H1f);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_newmedia_app_LargeImageDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_newmedia_app_LargeImageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LargeImageDialog largeImageDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(largeImageDialog, false);
        }
        largeImageDialog.com_ss_android_newmedia_app_LargeImageDialog__hide$___twin___();
    }

    public static void com_ss_android_newmedia_app_LargeImageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LargeImageDialog largeImageDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(largeImageDialog, true);
        }
        largeImageDialog.com_ss_android_newmedia_app_LargeImageDialog__onStart$___twin___();
    }

    public static void com_ss_android_newmedia_app_LargeImageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LargeImageDialog largeImageDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(largeImageDialog, false);
        }
        largeImageDialog.com_ss_android_newmedia_app_LargeImageDialog__onStop$___twin___();
    }

    public void setImage(String str) {
        setImage(str, null, null);
    }

    public void setThumbImageList(List<ImageInfo> list) {
        if (list != null) {
            this.mThumbImageInfoList.clear();
            this.mThumbImageInfoList.addAll(list);
        }
    }

    public void updatePageNumber(int i) {
        String strRelease;
        C2355191H1e c2355191H1e = this.mAdapter;
        if (c2355191H1e != null && this.mPageNumber != null && this.mShowPageNumber) {
            int count = c2355191H1e.getCount();
            int i2 = i + 1;
            if (i2 > 0 && i2 <= count) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i2);
                sb.append("/");
                sb.append(count);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "";
            }
            this.mPageNumber.setText(strRelease);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        String str;
        C2355201H1f c2355201H1f;
        if (message.what == 257 && this.mViewPager != null && this.mAdapter != null) {
            int i = message.arg1;
            Object obj = message.obj;
            if (!(obj instanceof String) || (str = (String) obj) == null || !isShowing()) {
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= 100) {
                i = 99;
            }
            int childCount = this.mViewPager.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mViewPager, i2).getTag();
                if ((tag instanceof C2355201H1f) && (c2355201H1f = (C2355201H1f) tag) != null && str.equals(c2355201H1f.LIZIZ)) {
                    c2355201H1f.LIZJ.setProgress(i);
                    TextView textView = c2355201H1f.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append("%");
                    textView.setText(StringBuilderCache.release(sb));
                }
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d05da);
        setCancelable(true);
        this.mDownloadView = findViewById(R.id.wty);
        this.mPageNumber = (TextView) findViewById(R.id.sy1);
        this.mViewPager = (ImageViewTouchViewPager) findViewById(R.id.kr__res_0x7f0a494b);
        this.mAdapter = new C2355191H1e(this, this.mContext);
        this.mViewPager.setOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.1H1i
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                this.a.handlePageChanged(i);
            }
        });
        this.mViewPager.setAdapter(this.mAdapter);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mDownloadView, new ACListenerS40S0100000_2(this, 1246));
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1H1h
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) throws Resources.NotFoundException {
                this.a.refreshData();
            }
        });
    }

    public void handlePageChanged(int i) {
        C2355201H1f c2355201H1f;
        if (this.mViewPager == null) {
            return;
        }
        updatePageNumber(i);
        int i2 = this.mLastIndex;
        this.mLastIndex = i;
        if (i2 >= 0 && i2 < this.mAdapter.getCount()) {
            ImageInfo imageInfoLJJI = this.mAdapter.LJJI(i2);
            ImageInfo imageInfoLJJI2 = this.mAdapter.LJJI(i);
            if (imageInfoLJJI != null && imageInfoLJJI2 != null) {
                int childCount = this.mViewPager.getChildCount();
                C2355201H1f c2355201H1f2 = null;
                C2355201H1f c2355201H1f3 = null;
                for (int i3 = 0; i3 < childCount; i3++) {
                    Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mViewPager, i3).getTag();
                    if ((tag instanceof C2355201H1f) && (c2355201H1f = (C2355201H1f) tag) != null) {
                        ImageInfo imageInfo = c2355201H1f.LIZ;
                        if (imageInfo == imageInfoLJJI) {
                            c2355201H1f2 = c2355201H1f;
                        }
                        if (imageInfo == imageInfoLJJI2) {
                            c2355201H1f3 = c2355201H1f;
                        }
                    }
                }
                if (c2355201H1f2 != null && c2355201H1f2.LJFF.getDrawable() != null) {
                    c2355201H1f2.LJFF.zoomTo(1.0f, 300.0f);
                }
                if (c2355201H1f3 != null && c2355201H1f3.LJFF.getDrawable() != null && (c2355201H1f3.LJFF.getDrawable() instanceof GifDrawable)) {
                    try {
                        GifDrawable gifDrawable = (GifDrawable) c2355201H1f3.LJFF.getDrawable();
                        gifDrawable.a.execute(new C2355281H1n(gifDrawable, gifDrawable));
                        ((GifDrawable) c2355201H1f3.LJFF.getDrawable()).start();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.new3.ap.lar9", "hpagcha1", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    public LargeImageDialog(Context context, BaseImageManager baseImageManager) {
        this(context, baseImageManager, false);
    }

    public void setImage(String str, String str2) {
        setImage(str, str2, null);
    }

    public void onImageLoaded(String str, Object obj) {
        C2355191H1e c2355191H1e;
        if (isShowing() && (c2355191H1e = this.mAdapter) != null) {
            c2355191H1e.LJJII(str, obj);
        }
    }

    public void safelySetViewEnabled(View view, boolean z) {
        if (view != null && view.isEnabled() != z) {
            view.setEnabled(z);
        }
    }

    public void setImageList(List<ImageInfo> list, int i) {
        this.mList.clear();
        if (list != null) {
            this.mList.addAll(list);
        }
        this.mPendingIndex = i;
    }

    @Override // X.InterfaceC1277660jFB
    public void publishProgress(int i, String str) {
        Message messageObtainMessage = this.mHandler.obtainMessage(257);
        messageObtainMessage.arg1 = i;
        messageObtainMessage.obj = str;
        this.mHandler.sendMessage(messageObtainMessage);
    }

    public void setImage(String str, String str2, Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(new ImageInfo(str, str2));
        }
        setImageList(arrayList, 0);
        if (bitmap != null && !StringUtils.isEmpty(str)) {
            this.mCache.LIZJ(str, bitmap);
        }
    }

    public LargeImageDialog(Context context, BaseImageManager baseImageManager, boolean z) {
        super(context, android.R.style.Theme.NoTitleBar);
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LargeImageDialog_<init>_mHandler");
        this.mHandler = weakHandler;
        this.mList = new ArrayList();
        this.mThumbImageInfoList = new ArrayList();
        this.mPendingIndex = -1;
        this.mLastIndex = -1;
        this.mShowPageNumber = true;
        this.mCloseListener = new ACListenerS40S0100000_2(this, 1245);
        this.mContext = context;
        this.mImageMgr = baseImageManager;
        this.mFitToScreen = z;
        this.mCache = new C2355261H1l<>(16);
    }
}
