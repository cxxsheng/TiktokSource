package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1072280dtv;
import X.C1081890e9Q;
import X.C1849620y7h;
import X.C513990Jz0;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPInteractiveSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.LongPressPanelInteractiveModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMContactAdapter;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelMoreFriendsContact;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelSocialNetworkGroupContact;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import com.ss.android.ugc.aweme.im.service.experiment.SharePanelSocialNetworkCreateGroup;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class LPPForward2FriendModule extends LongPressPanelAbsModule {
    public RecyclerView g;
    public final long h = System.currentTimeMillis();
    public final LPPInteractiveSpace i = LPPInteractiveSpace.PRIORITY_FORWARD_2_FRIEND;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPForward2FriendModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.i;
    }

    public final RecyclerView LJIJI() {
        if (this.g == null) {
            this.g = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJJLI().LIZIZ.LIZ, R.id.p3o);
        }
        RecyclerView recyclerView = this.g;
        Intrinsics.checkNotNull(recyclerView);
        return recyclerView;
    }

    public final LongPressPanelIMContactAdapter LJJIL() {
        RecyclerView.Adapter adapter = LJIJI().getAdapter();
        if (adapter instanceof LongPressPanelIMContactAdapter) {
            return (LongPressPanelIMContactAdapter) adapter;
        }
        return null;
    }

    public final void LJJIZ() {
        MutableLiveData<Long> mutableLiveData;
        getUiManager().setVisibility(LongPressPanelInteractiveModule.class, 8);
        LPPFunctionConfig.LPPFunctionConfigData lPPFunctionConfigData = LPPFunctionConfig.LIZ;
        if (LPPFunctionConfig.LIZ(LJIL().LIZIZ())) {
            LJIJI().setVisibility(8);
        }
        C1072280dtv.LIZLLL(0, getAweme(), LJIL().b, "", false, false);
        C1072280dtv.LJ(null, LJIL().b, LJIL().LIZJ());
        LJIL();
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = LJIJ().LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (mutableLiveData = longPressPanelViewModelLIZLLL.s) != null) {
            mutableLiveData.setValue(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0179  */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ() {
        /*
            Method dump skipped, instructions count: 857
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPForward2FriendModule.LJJIIJ():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!AccountProxyService.userService().isLogin()) {
            return 8;
        }
        return 0;
    }

    public final void LJJJIL(Throwable th) {
        LJJIZ();
        IExternalShareService shareService = IMProxy.get().getShareService();
        String strLJJIFFI = LJJIFFI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("occasion: ");
        sb.append(LJIL().j.name());
        sb.append(", load error");
        shareService.LJJJJLL(null, strLJJIFFI, "share contact list", StringBuilderCache.release(sb));
        String strLJJIFFI2 = LJJIFFI();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hide view because load error: ");
        sb2.append(th.getMessage());
        CrashlyticsWrapper.log(strLJJIFFI2, StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = new View(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(0, 0));
        view.setVisibility(8);
        LJIL();
        return view;
    }

    public final void LJJJJI(final List<IMContact> list, boolean z) {
        boolean z2;
        MutableLiveData<IMContact> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        LongPressPanelIMContactAdapter longPressPanelIMContactAdapterLJJIL;
        LongPressPanelIMContactAdapter longPressPanelIMContactAdapterLJJIL2;
        ViewTreeObserver viewTreeObserver;
        IUserActiveViewModel userViewModel;
        MutableLiveData<Boolean> mutableLiveData3;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = z;
        if (list.isEmpty()) {
            LJJIZ();
            IExternalShareService shareService = IMProxy.get().getShareService();
            String strLJJIFFI = LJJIFFI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("occasion: ");
            sb.append(LJIL().j.name());
            sb.append(", hide view because contacts is empty");
            shareService.LJJJJLL(null, strLJJIFFI, "share contact list", StringBuilderCache.release(sb));
            CrashlyticsWrapper.logExcludePoorDevice(LJJIFFI(), "hide view because contacts is empty");
            return;
        }
        getUiManager().setVisibility(LongPressPanelInteractiveModule.class, 0);
        getUiManager().setVisibility(LPPForward2FriendModule.class, 0);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getUiManager().rootView(), R.id.p3v);
        if (textView != null) {
            textView.setVisibility(0);
            if (LJIL().LIZ()) {
                LongPressPanelUtils.LIZ.getClass();
                LongPressPanelUtils.LJIILLIIL(textView, null);
            }
            textView.setText(ImSharePanelTextConfigExp.LIZIZ(textView.getText().toString(), ImSharePanelTextConfigExp.LIZ().LJI()));
        }
        IImUserActiveService userActiveStatusService = IMProxy.get().getUserActiveStatusService();
        if (userActiveStatusService != null && (userViewModel = userActiveStatusService.getUserViewModel(LJIJJLI().LIZIZ.LIZJ(), UserActiveFetchScene.LONG_PRESS_PULL)) != null) {
            userViewModel.l80(new ArrayList(list), UserActiveFetchScene.LONG_PRESS_PULL, 0);
            LongPressPanelViewModel longPressPanelViewModelLIZLLL = LJIJ().LIZLLL();
            if (longPressPanelViewModelLIZLLL != null && (mutableLiveData3 = longPressPanelViewModelLIZLLL.d) != null) {
                mutableLiveData3.observe(LJIJ().LIZJ(), new C513990Jz0(new ALambdaS908S0100000_24(userViewModel, 426)));
            }
        } else {
            CrashlyticsWrapper.log(LJJIFFI(), "initUserActiveStatus failed because viewModel is null");
        }
        if (booleanRef.element && list.size() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        booleanRef.element = z2;
        if (LJIJI().getAdapter() == null) {
            LJIJI().setAdapter(new LongPressPanelIMContactAdapter(LJIL(), LJIJJLI(), list, new ALambdaS961S0100000_24(this, 49)));
        } else {
            LongPressPanelIMContactAdapter longPressPanelIMContactAdapterLJJIL3 = LJJIL();
            if (longPressPanelIMContactAdapterLJJIL3 != null) {
                int size = longPressPanelIMContactAdapterLJJIL3.c.size();
                longPressPanelIMContactAdapterLJJIL3.c.addAll(list);
                longPressPanelIMContactAdapterLJJIL3.notifyItemRangeInserted(size, list.size());
                longPressPanelIMContactAdapterLJJIL3.LLLLJI();
            }
        }
        LJIJI().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0eAc
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                MutableLiveData<Long> mutableLiveData4;
                LongPressPanelViewModel longPressPanelViewModelLIZLLL2 = this.a.LJIJ().LIZLLL();
                if (longPressPanelViewModelLIZLLL2 != null && (mutableLiveData4 = longPressPanelViewModelLIZLLL2.s) != null) {
                    mutableLiveData4.setValue(Long.valueOf(System.currentTimeMillis()));
                }
                this.a.LJIJI().removeOnLayoutChangeListener(this);
            }
        });
        View view = getView();
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0eAb
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    C1082700eAj.LIZ((booleanRef.element ? 1 : 0) + list.size(), this.a.h, System.currentTimeMillis(), true);
                    try {
                        View view2 = this.a.getView();
                        if (view2 != null && (viewTreeObserver2 = view2.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.mod1.bu.ho.LPPForward2FriendModule$onImRelationLoadSuccess$2", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        SharePanelSocialNetworkCreateGroup.LIZ.getClass();
        if (SharePanelSocialNetworkCreateGroup.LIZ() && !LJIL().K) {
            IMProxy.get().getShareService().LJLZ();
            C1081890e9Q c1081890e9QLJII = C1849620y7h.LIZ.LJII();
            if (c1081890e9QLJII != null && (longPressPanelIMContactAdapterLJJIL2 = LJJIL()) != null && longPressPanelIMContactAdapterLJJIL2.getItemCount() >= 4) {
                LongPressPanelIMContactAdapter longPressPanelIMContactAdapterLJJIL4 = LJJIL();
                if (longPressPanelIMContactAdapterLJJIL4 != null) {
                    LongPressPanelSocialNetworkGroupContact longPressPanelSocialNetworkGroupContact = new LongPressPanelSocialNetworkGroupContact(c1081890e9QLJII);
                    int size2 = longPressPanelIMContactAdapterLJJIL4.c.size();
                    longPressPanelIMContactAdapterLJJIL4.c.add(3, longPressPanelSocialNetworkGroupContact);
                    longPressPanelIMContactAdapterLJJIL4.notifyItemRangeInserted(size2, 1);
                    longPressPanelIMContactAdapterLJJIL4.LLLLJI();
                }
            } else {
                LongPressPanelIMContactAdapter longPressPanelIMContactAdapterLJJIL5 = LJJIL();
                if (longPressPanelIMContactAdapterLJJIL5 != null) {
                    LongPressPanelSocialNetworkGroupContact longPressPanelSocialNetworkGroupContact2 = new LongPressPanelSocialNetworkGroupContact(c1081890e9QLJII);
                    int size3 = longPressPanelIMContactAdapterLJJIL5.c.size();
                    int size4 = longPressPanelIMContactAdapterLJJIL5.c.size();
                    longPressPanelIMContactAdapterLJJIL5.c.add(size3, longPressPanelSocialNetworkGroupContact2);
                    longPressPanelIMContactAdapterLJJIL5.notifyItemRangeInserted(size4, 1);
                    longPressPanelIMContactAdapterLJJIL5.LLLLJI();
                }
            }
        }
        if (booleanRef.element && (longPressPanelIMContactAdapterLJJIL = LJJIL()) != null) {
            LongPressPanelMoreFriendsContact longPressPanelMoreFriendsContact = new LongPressPanelMoreFriendsContact();
            int size5 = longPressPanelIMContactAdapterLJJIL.c.size();
            int size6 = longPressPanelIMContactAdapterLJJIL.c.size();
            longPressPanelIMContactAdapterLJJIL.c.add(size5, longPressPanelMoreFriendsContact);
            longPressPanelIMContactAdapterLJJIL.notifyItemRangeInserted(size6, 1);
            longPressPanelIMContactAdapterLJJIL.LLLLJI();
        }
        C1072280dtv.LIZLLL(list.size(), getAweme(), LJIL().b, LJIL().P, LJIL().LJFF(), booleanRef.element);
        LongPressPanelViewModel longPressPanelViewModelLIZLLL2 = LJIJ().LIZLLL();
        if (longPressPanelViewModelLIZLLL2 != null && (mutableLiveData2 = longPressPanelViewModelLIZLLL2.d) != null) {
            mutableLiveData2.observe(LJIJ().LIZJ(), new C513990Jz0(new ALambdaS908S0100000_24(this, 429)));
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL3 = LJIJ().LIZLLL();
        if (longPressPanelViewModelLIZLLL3 != null && (mutableLiveData = longPressPanelViewModelLIZLLL3.v) != null) {
            mutableLiveData.observe(LJIJ().LIZJ(), new C513990Jz0(new ALambdaS908S0100000_24(this, 430)));
        }
    }
}
