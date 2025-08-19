package com.tt.miniapp.business.ui;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.appbase.ui.toast.BdpToastService;
import com.bytedance.bdp.appbase.ui.toast.ToastView;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IToastView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.util.ToolUtils;

/* loaded from: classes43.dex */
public class BdpToastServiceImpl extends BdpToastService {
    public BdpAppContext mBdpAppContext;

    public BdpToastServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mBdpAppContext = bdpAppContext;
    }

    public Bitmap resizeBitmapToIconSize(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = 50;
        Matrix matrix = new Matrix();
        matrix.postScale(f / width, f / height);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    private void requestIcon(final String str, final BdpToast bdpToast, final BdpToastService.CreateToastCallback createToastCallback) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.business.ui.BdpToastServiceImpl.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                byte[] bArrSyncLoadMainPkgFileDao = ((AbsPkgSource) BdpToastServiceImpl.this.mBdpAppContext.getService(AbsPkgSource.class)).syncLoadMainPkgFileDao(str);
                if (bArrSyncLoadMainPkgFileDao != null) {
                    Bitmap bitmapDecodeByteArray = ToolUtils.decodeByteArray(bArrSyncLoadMainPkgFileDao);
                    if (bitmapDecodeByteArray != null) {
                        final Bitmap bitmapResizeBitmapToIconSize = BdpToastServiceImpl.this.resizeBitmapToIconSize(bitmapDecodeByteArray);
                        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.business.ui.BdpToastServiceImpl.2.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                bdpToast.setIcon(bitmapResizeBitmapToIconSize);
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                createToastCallback.onSucceed(bdpToast);
                            }
                        });
                        return;
                    } else {
                        createToastCallback.onFailed("iconPath not found");
                        return;
                    }
                }
                createToastCallback.onFailed("iconPath not found");
            }
        });
    }

    private void setIcon(String str, String str2, BdpToast bdpToast, BdpToastService.CreateToastCallback createToastCallback) {
        BdpAppContext bdpAppContext;
        if (!TextUtils.isEmpty(str2) && (bdpAppContext = this.mBdpAppContext) != null) {
            if (((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).syncFindFileInMainPkg(str2) != null) {
                requestIcon(str2, bdpToast, createToastCallback);
                return;
            } else {
                createToastCallback.onFailed("iconPath not found");
                return;
            }
        }
        bdpToast.setIcon(str);
        createToastCallback.onSucceed(bdpToast);
    }

    @Override // com.bytedance.bdp.appbase.ui.toast.BdpToastService
    public void makeText(Activity activity, final CharSequence charSequence, final long j, String str, String str2, final BdpToastService.CreateToastCallback createToastCallback) {
        final IToastView iToastViewCreateToastView = ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).createToastView(activity);
        if (iToastViewCreateToastView == null) {
            iToastViewCreateToastView = new ToastView(activity);
        }
        BdpToast bdpToast = new BdpToast(activity, iToastViewCreateToastView);
        if (getAppContext() != null) {
            bdpToast.setContextId(getAppContext().getUniqueId());
        }
        setIcon(str, str2, bdpToast, new BdpToastService.CreateToastCallback() { // from class: com.tt.miniapp.business.ui.BdpToastServiceImpl.1
            @Override // com.bytedance.bdp.appbase.ui.toast.BdpToastService.CreateToastCallback
            public void onSucceed() {
            }

            @Override // com.bytedance.bdp.appbase.ui.toast.BdpToastService.CreateToastCallback
            public void onFailed(String str3) {
                createToastCallback.onFailed(str3);
            }

            @Override // com.bytedance.bdp.appbase.ui.toast.BdpToastService.CreateToastCallback
            public void onSucceed(BdpToast bdpToast2) {
                bdpToast2.setDuration(j);
                if (iToastViewCreateToastView.getIconVisibility()) {
                    bdpToast2.setText(CharacterUtils.trimString((String) charSequence, 16, false, "..."));
                } else {
                    bdpToast2.setText(charSequence);
                }
                createToastCallback.onSucceed(bdpToast2);
            }
        });
    }
}
