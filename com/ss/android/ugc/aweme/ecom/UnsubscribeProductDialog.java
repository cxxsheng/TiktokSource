package com.ss.android.ugc.aweme.ecom;

import X.C1503105nm;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.router.SmartRouter;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce.service.productcard.StatusResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ecom.UnsubscribeProductDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.productcard.ProductCard;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class UnsubscribeProductDialog extends BottomSheetDialog {
    public static final C1503105nm Companion = new Object() { // from class: X.05nm
    };
    public Disposable disposable;
    public final String eventType;
    public Aweme mAweme;
    public final Activity mContext;
    public CoordinatorLayout mRootView;
    public String userName;

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        dismiss();
    }

    public final Disposable getDisposable() {
        return this.disposable;
    }

    public final CoordinatorLayout getMRootView() {
        return this.mRootView;
    }

    public final void jumpIntoSetting() {
        SmartRouter.buildRoute(this.mContext, "sslocal://setting/common").open();
        dismiss();
    }

    private final void logClickUnsubscribeEvent() {
        String authorUid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        Aweme aweme = this.mAweme;
        String aid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme2 = this.mAweme;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("to_status", "off");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_product_subscription", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ecom.UnsubscribeProductDialog", "com.ss.android.ugc.aweme.ecom.UnsubscribeProductDialog", "logClickUnsubscribeEvent", "()V", "0");
    }

    public final void doUnsubscribe() {
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
            return;
        }
        dismiss();
        if (this.mAweme == null) {
            return;
        }
        logClickUnsubscribeEvent();
        Single.create(new SingleOnSubscribe() { // from class: X.10oy
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<StatusResponse> emitter) {
                ProductCard productCard;
                String secKolId;
                InterfaceC19403410ov productCardService;
                StatusResponse statusResponseLIZJ;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                Aweme aweme = this.LIZ.mAweme;
                if (aweme != null && (productCard = aweme.productCard) != null && (secKolId = productCard.getSecKolId()) != null) {
                    ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
                    if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null && (productCardService = iCommerceServiceCreateICommerceServicebyMonsterPlugin.getProductCardService()) != null && (statusResponseLIZJ = productCardService.LIZJ(secKolId, false)) != null) {
                        emitter.onSuccess(statusResponseLIZJ);
                    } else {
                        emitter.onError(new Throwable());
                    }
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<StatusResponse>() { // from class: X.05nn
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                DmtToast.makeNegativeToast(this.a.getContext(), R.string.__res_0x7f112c1b).show();
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(StatusResponse statusResponse) {
                StatusResponse statusResponse2 = statusResponse;
                Intrinsics.checkNotNullParameter(statusResponse2, "statusResponse");
                if (statusResponse2.getStatusCode() == 0) {
                    Context context = this.a.getContext();
                    String string = this.a.getContext().getString(R.string.__res_0x7f111c71);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{this.a.userName}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    DmtToast.makePositiveToast(context, str).show();
                    UnsubscribeProductDialog unsubscribeProductDialog = this.a;
                    EventBusWrapper.post(new C1503305no(unsubscribeProductDialog.mAweme, unsubscribeProductDialog.eventType));
                }
            }
        });
    }

    public final void setDisposable(Disposable disposable) {
        this.disposable = disposable;
    }

    public final void setMRootView(CoordinatorLayout coordinatorLayout) {
        this.mRootView = coordinatorLayout;
    }

    private final void configureBottomSheetBehavior(View view) {
        Intrinsics.checkNotNull(view);
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.05nl
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i == 5) {
                        this.LIZ.dismiss();
                        bottomSheetBehaviorFrom.setState(4);
                    }
                }
            });
        }
    }

    public final void setAweme(Aweme aweme) {
        String nickname;
        User author;
        this.mAweme = aweme;
        if (aweme == null || (author = aweme.getAuthor()) == null || (nickname = author.getNickname()) == null) {
            nickname = "";
        }
        this.userName = nickname;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        int dimensionPixelSize;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d217b);
        this.mRootView = (CoordinatorLayout) findViewById(R.id.root_layout);
        View viewFindViewById = findViewById(R.id.l5u);
        Intrinsics.checkNotNull(viewFindViewById);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1943));
        View viewFindViewById2 = findViewById(R.id.r4c);
        Intrinsics.checkNotNull(viewFindViewById2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 1944));
        View viewFindViewById3 = findViewById(R.id.b5b);
        Intrinsics.checkNotNull(viewFindViewById3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 1945));
        C1503105nm c1503105nm = Companion;
        Activity ownerActivity = getOwnerActivity();
        c1503105nm.getClass();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Intrinsics.checkNotNull(ownerActivity);
        ownerActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c1503105nm.getClass();
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        int i2 = i - dimensionPixelSize;
        Window window = getWindow();
        if (window != null) {
            if (i2 == 0) {
                i2 = -1;
            }
            window.setLayout(-1, i2);
            configureBottomSheetBehavior(this.mRootView);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            setCanceledOnTouchOutside(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnsubscribeProductDialog(Activity mContext, String eventType) {
        super(mContext, R.style.__res_0x7f120924);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.mContext = mContext;
        this.eventType = eventType;
        setOwnerActivity(mContext);
    }
}
