package com.ss.android.ugc.aweme.feed;

import X.C1093680eSR;
import X.C21629419e5;
import X.InterfaceC2238708j8;
import Y.ACListenerS562S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DeleteItemParam;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;

/* loaded from: classes38.dex */
public class DeleteDialog extends BottomSheetDialog {
    public Aweme mAweme;
    public Activity mContext;
    public String mEventType;
    public InterfaceC2238708j8<C21629419e5> mOnInternalEventListener;
    public int mPageType;
    public CoordinatorLayout mRootView;
    public C1093680eSR mShareParam;
    public SheetAction unPinAction;

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        dismiss();
    }

    public void showDeleteConfirmDialog() {
        DmtDialog.Builder builder = new DmtDialog.Builder(this.mContext);
        builder.setTitle(R.string.__res_0x7f112319);
        builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(R.string.__res_0x7f112316, new ACListenerS562S0100000_42(this, 6));
        builder.create().showDefaultDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        showDeleteConfirmDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(View view) {
        cancel();
    }

    public void onClick(View view) {
        showDeleteConfirmDialog();
    }

    public void setAweme(Aweme aweme) {
        this.mAweme = aweme;
    }

    private void configureBottomSheetBehavior(View view) {
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) view.getParent());
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.15vd
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View view2, float f) {
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View view2, int i) {
                    if (i == 5) {
                        this.LIZIZ.dismiss();
                        bottomSheetBehaviorFrom.setState(4);
                    }
                }
            });
        }
    }

    public static int getScreenHeight(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int getStatusBarHeight(Context context) {
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public void postAction(int i) {
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.mOnInternalEventListener;
        if (interfaceC2238708j8 != null) {
            interfaceC2238708j8.onInternalEvent(new C21629419e5(i, new DeleteItemParam(this.mAweme, null)));
        }
    }

    /* renamed from: onUnPinClick, reason: merged with bridge method [inline-methods] */
    public void lambda$onCreate$1(View view) {
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("");
        Aweme aweme = this.mAweme;
        if (aweme != null && aweme.isMeteor()) {
            builder.LJIIJ.putInt("is_meteormode", 1);
        } else {
            builder.LJIIJ.putInt("is_meteormode", 0);
        }
        builder.LJIIJ.putString("enter_method", this.mShareParam.LIZLLL);
        this.unPinAction.execute(view.getContext(), new SharePackage(builder));
        dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00c9  */
    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r6) {
        /*
            r5 = this;
            super.onCreate(r6)
            r0 = 2131560505(0x7f0d0839, float:1.8746384E38)
            r5.setContentView(r0)
            r0 = 2131392862(0x7f0a795e, float:1.8406364E38)
            android.view.View r0 = r5.findViewById(r0)
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r0
            r5.mRootView = r0
            com.ss.android.ugc.aweme.share.ShareActionService r1 = com.ss.android.ugc.aweme.share.ShareActionImpl.LJJJLIIL()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.mAweme
            com.ss.android.ugc.aweme.sharer.ui.SheetAction r0 = r1.LJJIIJ(r0)
            r5.unPinAction = r0
            r0 = 2131372556(0x7f0a2a0c, float:1.8365178E38)
            android.view.View r2 = r5.findViewById(r0)
            Y.ACListenerS79S0100000_42 r1 = new Y.ACListenerS79S0100000_42
            r0 = 23
            r1.<init>(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            r0 = 2131411250(0x7f0ac132, float:1.844366E38)
            android.view.View r4 = r5.findViewById(r0)
            Y.ACListenerS79S0100000_42 r1 = new Y.ACListenerS79S0100000_42
            r0 = 24
            r1.<init>(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r4, r1)
            r0 = 2131366365(0x7f0a11dd, float:1.8352621E38)
            android.view.View r2 = r5.findViewById(r0)
            Y.ACListenerS79S0100000_42 r1 = new Y.ACListenerS79S0100000_42
            r0 = 28
            r1.<init>(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            r0 = 2131411249(0x7f0ac131, float:1.8443657E38)
            android.view.View r3 = r5.findViewById(r0)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r0 = 2131411251(0x7f0ac133, float:1.8443661E38)
            android.view.View r2 = r5.findViewById(r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.mAweme
            if (r0 == 0) goto Lc9
            boolean r0 = r0.isTop()
            if (r0 == 0) goto Lc9
            X.0e8V r0 = com.ss.android.ugc.aweme.share.ShareDependService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.share.ShareDependService r1 = X.C1081320e8V.LIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.mAweme
            int r0 = r1.LJ(r0)
            if (r0 == 0) goto Lc9
            r0 = 2131247689(0x7f084249, float:1.8111918E38)
            r3.setImageResource(r0)
            com.ss.android.ugc.aweme.sharer.ui.SheetAction r0 = r5.unPinAction
            r0.setLabel(r2)
        L8b:
            android.app.Activity r0 = r5.getOwnerActivity()
            int r2 = getScreenHeight(r0)
            android.content.Context r0 = r5.getContext()
            int r0 = getStatusBarHeight(r0)
            int r2 = r2 - r0
            android.view.Window r1 = r5.getWindow()
            if (r1 == 0) goto Lc8
            r0 = -1
            if (r2 != 0) goto La6
            r2 = -1
        La6:
            r1.setLayout(r0, r2)
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r5.mRootView
            r5.configureBottomSheetBehavior(r0)
            r2 = 80
            r1.setGravity(r2)
            android.view.Window r0 = r5.getWindow()
            android.view.WindowManager$LayoutParams r1 = r0.getAttributes()
            r1.gravity = r2
            android.view.Window r0 = r5.getWindow()
            r0.setAttributes(r1)
            r0 = 1
            r5.setCanceledOnTouchOutside(r0)
        Lc8:
            return
        Lc9:
            r0 = 8
            r4.setVisibility(r0)
            goto L8b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.DeleteDialog.onCreate(android.os.Bundle):void");
    }

    public DeleteDialog(Activity activity, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8, String str, int i) {
        this(activity, interfaceC2238708j8, str, i, R.style.__res_0x7f120924, null);
    }

    public DeleteDialog(Activity activity, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8, String str, int i, int i2, C1093680eSR c1093680eSR) {
        super(activity, i2 < 0 ? R.style.__res_0x7f120924 : i2);
        this.mContext = activity;
        setOwnerActivity(activity);
        this.mOnInternalEventListener = interfaceC2238708j8;
        this.mEventType = str;
        this.mPageType = i;
        this.mShareParam = c1093680eSR;
    }
}
