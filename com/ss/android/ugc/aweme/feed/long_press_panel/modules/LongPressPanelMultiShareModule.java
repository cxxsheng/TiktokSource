package com.ss.android.ugc.aweme.feed.long_press_panel.modules;

import X.C1070210dqa;
import X.C1090680eNb;
import X.C1846690y2y;
import X.C962650b36;
import X.InterfaceC1066480dkZ;
import X.InterfaceC1066490dka;
import X.InterfaceC1091250eOW;
import X.InterfaceC841560Wt5;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPRootSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.impl.LongPressPanelFragmentImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.MaxHeightRelativeLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.im.service.experiment.ImFeedLppPostscriptAdjustExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareInputEmoticonExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LongPressPanelMultiShareModule extends LongPressPanelAbsModule {
    public final Lazy A;
    public final Lazy B;
    public int C;
    public int D;
    public int E;
    public final LPPRootSpace F;
    public final View g;
    public DuxButton h;
    public EditText i;
    public DuxButton j;
    public DuxButton k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1066480dkZ f9897m;
    public SocialIMViewModel n;
    public boolean o;
    public int p;
    public final boolean q;
    public final C1070210dqa r;
    public PopupWindow s;

    /* renamed from: t, reason: collision with root package name */
    public int f9898t;
    public final InterfaceC1066490dka u;
    public ViewStub v;
    public ViewStub w;
    public View x;
    public int y;
    public int z;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelMultiShareModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.F;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIJIIJIL() {
        Editable text;
        EditText editText = this.i;
        if (editText != null && (text = editText.getText()) != null) {
            text.clear();
        }
        LJJJJI(this.i);
        this.u.destroy();
        if (this.q) {
            LongPressPanelContext longPressPanelContextLJIJ = LJIJ();
            C1070210dqa listener = this.r;
            longPressPanelContextLJIJ.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            longPressPanelContextLJIJ.LIZIZ.remove(listener);
        }
        SocialIMViewModel socialIMViewModel = this.n;
        if (socialIMViewModel != null) {
            socialIMViewModel.Zk1();
        }
        PopupWindow popupWindow = this.s;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        this.s = null;
        InterfaceC1066480dkZ interfaceC1066480dkZ = this.f9897m;
        if (interfaceC1066480dkZ != null) {
            interfaceC1066480dkZ.onDestroy();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x011b A[PHI: r1
      0x011b: PHI (r1v78 com.ss.android.ugc.aweme.base.model.UrlModel) = (r1v77 com.ss.android.ugc.aweme.base.model.UrlModel), (r1v79 com.ss.android.ugc.aweme.base.model.UrlModel) binds: [B:124:0x0345, B:33:0x0119] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ() {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelMultiShareModule.LJJIIJ():void");
    }

    public final void LJJJJI(View view) {
        if (this.q) {
            InterfaceC1066480dkZ interfaceC1066480dkZ = this.f9897m;
            if (interfaceC1066480dkZ != null) {
                interfaceC1066480dkZ.LIZJ(false);
                return;
            }
            return;
        }
        KeyboardUtils.dismissKeyboard(view);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        SocialIMViewModel socialIMViewModel;
        MutableLiveData<List<IMContact>> mutableLiveData;
        List<IMContact> value;
        Intrinsics.checkNotNullParameter(params, "params");
        if (C962650b36.LIZIZ() && (socialIMViewModel = this.n) != null && (mutableLiveData = socialIMViewModel.e) != null && (value = mutableLiveData.getValue()) != null && value.size() > 0) {
            return 0;
        }
        return 8;
    }

    public final void LJJJIL(int i) {
        Long lValueOf;
        AwemeStatistics statistics;
        Aweme aweme = getAweme();
        String aid = null;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            lValueOf = Long.valueOf(statistics.getShareCount());
        } else {
            lValueOf = null;
        }
        Aweme aweme2 = getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        EventBusWrapper.post(new IMFakeWriteAwemeShareCountEvent("feed_panel_share", aid, i, lValueOf));
    }

    public final void LJJIZ(int i) {
        BottomSheetDialog bottomSheetDialog;
        BottomSheetBehavior<FrameLayout> behavior;
        MaxHeightRelativeLayout maxHeightRelativeLayout;
        View view = LJIJ().LIZ;
        if (view == null) {
            return;
        }
        if ((view instanceof MaxHeightRelativeLayout) && (maxHeightRelativeLayout = (MaxHeightRelativeLayout) view) != null) {
            maxHeightRelativeLayout.setMaxHeight(i);
        }
        Dialog dialog = LJIJ().LJFF;
        if ((dialog instanceof BottomSheetDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog) != null && (behavior = bottomSheetDialog.getBehavior()) != null) {
            behavior.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + i;
        }
        view.getLayoutParams().height = i;
    }

    public final void LJJJJIZL(IMContact iMContact) {
        if (getView() == null) {
            return;
        }
        HashMap map = new HashMap();
        if (iMContact instanceof IMUser) {
            map.put("to_user_id", String.valueOf(((IMUser) iMContact).getUid()));
        } else if (iMContact instanceof IMConversation) {
            String conversationId = ((IMConversation) iMContact).getConversationId();
            conversationId.toString();
            map.put("conversation_id", conversationId);
        }
        Function2<? super View, ? super Map<String, String>, Unit> function2 = LJIL().H;
        if (function2 != null) {
            View view = getView();
            Intrinsics.checkNotNull(view);
            function2.invoke(view, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public final void LJJIL(int i, Integer num) throws Resources.NotFoundException {
        DuxBasicPanelFragment duxBasicPanelFragment;
        if (!ImFeedLppPostscriptAdjustExp.LIZ()) {
            return;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            Fragment fragmentLIZJ = LJIJ().LIZJ();
            if ((fragmentLIZJ instanceof LongPressPanelFragmentImpl) && (duxBasicPanelFragment = (DuxBasicPanelFragment) fragmentLIZJ) != null) {
                duxBasicPanelFragment.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LJIJ().LIZIZ().getResources(), iIntValue));
            }
        }
        this.z = Math.max(i, 0);
        ViewExtensionFunctionsKt.setMargin(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ().LIZ, R.id.k_c_res_0x7f0a4cb9), 0, 0, 0, this.z);
        Resources resources = LJIJ().LIZIZ().getResources();
        if (resources != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060167);
            Window window = LJIJ().LJI;
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0dqa] */
    public LongPressPanelMultiShareModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.q = ImShareInputEmoticonExp.LIZ();
        this.r = new InterfaceC1091250eOW() { // from class: X.0dqa
            @Override // X.InterfaceC1091250eOW
            public final boolean LIZ() {
                InterfaceC1066480dkZ interfaceC1066480dkZ = this.LIZ.f9897m;
                if (interfaceC1066480dkZ != null) {
                    return interfaceC1066480dkZ.LIZ();
                }
                return false;
            }
        };
        this.u = C1846690y2y.LIZIZ.LJIIL();
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(409));
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(410));
        this.d = params;
        this.b = pUIManager;
        this.F = LPPRootSpace.SHARE;
    }
}
