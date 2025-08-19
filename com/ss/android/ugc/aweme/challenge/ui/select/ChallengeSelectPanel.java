package com.ss.android.ugc.aweme.challenge.ui.select;

import X.C1332800kg7;
import X.C811450Vlc;
import X.InterfaceC1332880kgF;
import Y.ADListenerS712S0100000_28;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeSelectParams;
import com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback;
import com.ss.android.ugc.aweme.challenge.ui.select.recommend.ChallengeRecommendController;
import com.ss.android.ugc.aweme.challenge.ui.select.utils.ChallengeSelectAppLogger;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.LiveCircleItem;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class ChallengeSelectPanel extends BottomSheetDialog implements InterfaceC1332880kgF {
    public DmtTextView btnCustomChallenge;
    public final IChallengeSelectCallback callback;
    public final Challenge challenge;
    public ChallengeRecommendController challengeRecommendController;
    public C1332800kg7 challengeSearchController;
    public final BehaviorSubject<Challenge> currentChallengeSubject;
    public final BehaviorSubject<LiveCircleItem> currentLiveCircleSubject;
    public ImageView iconBack;
    public int internalCurrentMode;
    public View layoutLoading;
    public View layoutNoNetwork;
    public View layoutPanel;
    public View layoutTopBar;
    public final LiveCircleItem liveCircleItem;
    public final boolean needLoadLiveCircleData;
    public final ChallengeSelectParams params;
    public DmtTextView tvTitle;

    @Override // android.app.Dialog
    public void onBackPressed() {
        if (this.internalCurrentMode == 1) {
            onSwitchToRecommendMode();
        } else {
            super.onBackPressed();
        }
    }

    private final void reportExposure() {
        ChallengeSelectAppLogger.LIZIZ(this.params.LIZ(), this.params.LJI(), this.params.LJFF());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        KeyboardUtils.dismissKeyboard(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        super.cancel();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        KeyboardUtils.dismissKeyboard(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        super.dismiss();
    }

    private final void initActions() {
        DmtTextView dmtTextView = this.btnCustomChallenge;
        ImageView imageView = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCustomChallenge");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new DebounceOnClickListener() { // from class: X.0kgB
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                ChallengeSelectAppLogger.LIZJ(this.a.params.LJ());
                this.a.onSwitchToSearchMode();
            }
        });
        ImageView imageView2 = this.iconBack;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconBack");
        } else {
            imageView = imageView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new DebounceOnClickListener() { // from class: X.0kgE
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                this.a.onSwitchToRecommendMode();
            }
        });
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0kg6
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.callback.LIZ();
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS712S0100000_28(this, 3));
    }

    private final void checkNetwork() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (!NetworkUtils.isNetworkAvailable(context)) {
            View view = this.layoutNoNetwork;
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutNoNetwork");
                view = null;
            }
            UIUtils.setViewVisibility(view, 0);
            View view3 = this.layoutPanel;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutPanel");
                view3 = null;
            }
            UIUtils.setViewVisibility(view3, 8);
            View view4 = this.layoutLoading;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutLoading");
                view4 = null;
            }
            UIUtils.setViewVisibility(view4, 8);
            View view5 = this.layoutTopBar;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutTopBar");
            } else {
                view2 = view5;
            }
            UIUtils.setViewVisibility(view2, 8);
        }
    }

    public void onDismiss() {
        ChallengeRecommendController challengeRecommendController = this.challengeRecommendController;
        C1332800kg7 c1332800kg7 = null;
        if (challengeRecommendController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("challengeRecommendController");
            challengeRecommendController = null;
        }
        challengeRecommendController.LJIILIIL.clear();
        challengeRecommendController.LJIIZILJ.unBindView();
        challengeRecommendController.LJIIZILJ.unBindModel();
        challengeRecommendController.LJIJI.unBindView();
        challengeRecommendController.LJIJI.unBindModel();
        C1332800kg7 c1332800kg72 = this.challengeSearchController;
        if (c1332800kg72 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("challengeSearchController");
        } else {
            c1332800kg7 = c1332800kg72;
        }
        Disposable disposable = c1332800kg7.LJIIL.c;
        if (disposable != null) {
            disposable.dispose();
        }
        c1332800kg7.LJIIL.unBindView();
        this.callback.LIZLLL();
    }

    public void onSwitchToRecommendMode() {
        this.internalCurrentMode = 0;
        DmtTextView dmtTextView = this.btnCustomChallenge;
        C1332800kg7 c1332800kg7 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCustomChallenge");
            dmtTextView = null;
        }
        UIUtils.setViewVisibility(dmtTextView, 0);
        ImageView imageView = this.iconBack;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconBack");
            imageView = null;
        }
        UIUtils.setViewVisibility(imageView, 8);
        DmtTextView dmtTextView2 = this.tvTitle;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            dmtTextView2 = null;
        }
        UIUtils.setText(dmtTextView2, getString(R.string.__res_0x7f1110d5));
        ChallengeRecommendController challengeRecommendController = this.challengeRecommendController;
        if (challengeRecommendController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("challengeRecommendController");
            challengeRecommendController = null;
        }
        UIUtils.setViewVisibility(challengeRecommendController.LJIIJJI, 0);
        UIUtils.setViewVisibility(challengeRecommendController.LJIIL, 0);
        C1332800kg7 c1332800kg72 = this.challengeSearchController;
        if (c1332800kg72 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("challengeSearchController");
        } else {
            c1332800kg7 = c1332800kg72;
        }
        UIUtils.setViewVisibility(c1332800kg7.LJIIIIZZ, 8);
        UIUtils.setViewVisibility(c1332800kg7.LJFF, 8);
        c1332800kg7.LJIIJJI.Ck0();
        c1332800kg7.LJI.setText("");
        KeyboardUtils.dismissKeyboard(c1332800kg7.LJI);
    }

    public void onSwitchToSearchMode() {
        this.internalCurrentMode = 1;
        DmtTextView dmtTextView = this.btnCustomChallenge;
        final C1332800kg7 c1332800kg7 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCustomChallenge");
            dmtTextView = null;
        }
        UIUtils.setViewVisibility(dmtTextView, 8);
        ImageView imageView = this.iconBack;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconBack");
            imageView = null;
        }
        UIUtils.setViewVisibility(imageView, 0);
        DmtTextView dmtTextView2 = this.tvTitle;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            dmtTextView2 = null;
        }
        UIUtils.setText(dmtTextView2, getString(R.string.__res_0x7f11109a));
        ChallengeRecommendController challengeRecommendController = this.challengeRecommendController;
        if (challengeRecommendController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("challengeRecommendController");
            challengeRecommendController = null;
        }
        UIUtils.setViewVisibility(challengeRecommendController.LJIIJJI, 8);
        UIUtils.setViewVisibility(challengeRecommendController.LJI, 8);
        UIUtils.setViewVisibility(challengeRecommendController.LJIIL, 8);
        C1332800kg7 c1332800kg72 = this.challengeSearchController;
        if (c1332800kg72 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("challengeSearchController");
        } else {
            c1332800kg7 = c1332800kg72;
        }
        UIUtils.setViewVisibility(c1332800kg7.LJIIIIZZ, 0);
        UIUtils.setViewVisibility(c1332800kg7.LJFF, 0);
        TimonTransmit.android_view_View_post(c1332800kg7.LJI, new Runnable() { // from class: X.0kgD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1332800kg7.LJI.requestFocus();
            }
        });
        TimonTransmit.android_view_View_postDelayed(c1332800kg7.LJI, new Runnable() { // from class: X.0kgC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                KeyboardUtils.openKeyboardImplicit(c1332800kg7.LJI);
            }
        }, 0L);
    }

    private final String getString(int i) {
        String string = getContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.InterfaceC1332880kgF
    public void refreshCreationId(String str) {
        C1332800kg7 c1332800kg7 = this.challengeSearchController;
        if (c1332800kg7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("challengeSearchController");
            c1332800kg7 = null;
        }
        if (str != null) {
            c1332800kg7.LJIIL.e = str;
        } else {
            c1332800kg7.getClass();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.0kg5] */
    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0655);
        View viewFindViewById = findViewById(R.id.xo_);
        C811450Vlc.LIZ(this, viewFindViewById, false, false);
        this.iconBack = (ImageView) findViewById(R.id.kzf);
        this.tvTitle = (DmtTextView) findViewById(R.id.tv_title);
        this.btnCustomChallenge = (DmtTextView) findViewById(R.id.cgz);
        this.layoutNoNetwork = findViewById(R.id.oeb);
        this.layoutPanel = findViewById(R.id.oep);
        this.layoutLoading = findViewById(R.id.mub);
        this.layoutTopBar = findViewById(R.id.oi_);
        this.challengeRecommendController = new ChallengeRecommendController(viewFindViewById, this.params, this.callback, this.currentChallengeSubject, this.currentLiveCircleSubject, this);
        this.challengeSearchController = new C1332800kg7(viewFindViewById, this.params, new IChallengeSelectCallback() { // from class: X.0kg5
            public final /* synthetic */ IChallengeSelectCallback LIZ;

            @Override // com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback
            public final void LIZ() {
                this.LIZ.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback
            public final void LIZJ() {
                this.LIZ.LIZJ();
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback
            public final void LIZLLL() {
                this.LIZ.LIZLLL();
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback
            public final void LJ(String creationId) {
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                this.LIZ.LJ(creationId);
            }

            {
                this.LIZ = this.LIZIZ.callback;
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback
            public final void LIZIZ(LiveCircleItem circleItem) {
                Intrinsics.checkNotNullParameter(circleItem, "circleItem");
                this.LIZIZ.callback.LIZIZ(circleItem);
                this.LIZIZ.dismiss();
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback
            public final void LJFF(Challenge challenge, String source, boolean z) {
                Intrinsics.checkNotNullParameter(challenge, "challenge");
                Intrinsics.checkNotNullParameter(source, "source");
                this.LIZIZ.callback.LJFF(challenge, source, z);
                this.LIZIZ.dismiss();
            }
        }, this.currentChallengeSubject);
        initActions();
        checkNetwork();
        reportExposure();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeSelectPanel(Context context, ChallengeSelectParams params, IChallengeSelectCallback callback) {
        BehaviorSubject<Challenge> behaviorSubjectCreate;
        BehaviorSubject<LiveCircleItem> behaviorSubjectCreate2;
        super(context, R.style.__res_0x7f1206a0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.params = params;
        this.callback = callback;
        Challenge challengeLIZJ = params.LIZJ();
        this.challenge = challengeLIZJ;
        LiveCircleItem liveCircleItemLIZLLL = params.LIZLLL();
        this.liveCircleItem = liveCircleItemLIZLLL;
        boolean zLIZIZ = params.LIZIZ();
        this.needLoadLiveCircleData = zLIZIZ;
        if (challengeLIZJ != null) {
            Challenge challenge = new Challenge();
            challenge.setCid(challengeLIZJ.getCid());
            challenge.setChallengeName(challengeLIZJ.getChallengeName());
            behaviorSubjectCreate = BehaviorSubject.createDefault(challenge);
            Intrinsics.checkNotNull(behaviorSubjectCreate);
        } else {
            behaviorSubjectCreate = BehaviorSubject.create();
            Intrinsics.checkNotNull(behaviorSubjectCreate);
        }
        this.currentChallengeSubject = behaviorSubjectCreate;
        if (liveCircleItemLIZLLL != null && zLIZIZ) {
            LiveCircleItem liveCircleItem = new LiveCircleItem();
            liveCircleItem.circleId = liveCircleItemLIZLLL.circleId;
            liveCircleItem.circleName = liveCircleItemLIZLLL.circleName;
            behaviorSubjectCreate2 = BehaviorSubject.createDefault(liveCircleItem);
            Intrinsics.checkNotNull(behaviorSubjectCreate2);
        } else {
            behaviorSubjectCreate2 = BehaviorSubject.create();
            Intrinsics.checkNotNull(behaviorSubjectCreate2);
        }
        this.currentLiveCircleSubject = behaviorSubjectCreate2;
    }
}
