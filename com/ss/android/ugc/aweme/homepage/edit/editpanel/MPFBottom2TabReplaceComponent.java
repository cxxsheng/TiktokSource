package com.ss.android.ugc.aweme.homepage.edit.editpanel;

import X.AbstractC21647719h2;
import X.AbstractC2208801BQd;
import X.AnonymousClass0344;
import X.C039G;
import X.C0O4K;
import X.C1016770cSO;
import X.C1016780cSP;
import X.C1016790cSQ;
import X.C1360100lO9;
import X.C1462005h9;
import X.C1462205hB;
import X.C14HE;
import X.C1BJ3;
import X.C1BJL;
import X.C1BKP;
import X.C1BO5;
import X.C1BOT;
import X.C1BP6;
import X.C1BPH;
import X.C1BTG;
import X.C1D5G;
import X.C20640815j1;
import X.C218300m2;
import X.C2208191BNu;
import X.C2208201BNv;
import X.C2208211BNw;
import X.C2208221BNx;
import X.C2208231BNy;
import X.C2208361BOl;
import X.C2208371BOm;
import X.C2208461BOv;
import X.C565630M0g;
import X.C781740Uen;
import X.C782350Ufm;
import X.C788130Up6;
import X.C858800Xfn;
import X.C920003bv;
import X.C975560bNv;
import X.InterfaceC1095110eUk;
import X.InterfaceC1462105hA;
import X.InterfaceC2208311BOg;
import X.InterfaceC2209471BSs;
import X.InterfaceC497780JXh;
import X.InterpolatorC699100RNp;
import Y.ACListenerS79S0100000_42;
import Y.ACListenerS82S0100000_46;
import Y.AObserverS273S0100000_46;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.MPFBottom2TabReplaceComponent;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.experiment.Bottom2TabEditSettings;
import com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceCheckHelper;
import com.ss.android.ugc.aweme.homepage.multitabs.ui.maintabconfig.DragType;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpSwitchAccountBottom2ReplaceDisableFix;
import com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MPFBottom2TabReplaceComponent extends BaseComponent<ViewModel> implements C1BJL {
    public static final /* synthetic */ Collection r;
    public C2208371BOm a;
    public C2208221BNx e;
    public C2208201BNv f;
    public C1462205hB g;
    public FrameLayout h;
    public String i;
    public String j;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 757));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 277));
    public final List<InterfaceC497780JXh> d = new ArrayList();
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 276));
    public final C2208211BNw l = new IAccountService.ILoginOrLogoutListener() { // from class: X.1BNw
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "MPFBottom2TabReplaceComponent";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Bottom2TabReplace] onAccountResult, type: ");
            sb.append(i);
            sb.append(", success: ");
            sb.append(z);
            sb.append(", loginReasonType: ");
            sb.append(i2);
            c806920VeJ.LIZLLL("TabEdit", StringBuilderCache.release(sb));
            this.a.LLIIII();
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final C975560bNv f10365m = C975560bNv.LIZ;
    public final C1016770cSO n = new InterfaceC2209471BSs() { // from class: X.0cSO
        @Override // X.InterfaceC2209471BSs
        public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
            String title;
            AnonymousClass0344 anonymousClass0344LIZ;
            CharSequence charSequenceRelease;
            final String str3;
            boolean zLLFZ = this.a.LLFZ(null, false);
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Bottom2TabReplace] tabChangeListener, toFragmentTag: ");
            sb.append(str);
            sb.append(", res ");
            sb.append(zLLFZ);
            sb.append(", params ");
            sb.append(bundle);
            c806920VeJ.LIZLLL("TabEdit", StringBuilderCache.release(sb));
            if (bundle != null && bundle.getBoolean("from_top_bottom_replace")) {
                final String tabId = bundle.getString("key_replace_to_bottom_tab_id");
                String string = bundle.getString("key_replace_to_top_tab_id");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[Bottom2TabReplace] tabChangeListener, from_top_bottom_replace newBottomTabId ");
                sb2.append(tabId);
                sb2.append(", newTopTabId ");
                sb2.append(string);
                c806920VeJ.LIZLLL("TabEdit", StringBuilderCache.release(sb2));
                if (tabId != null && tabId.length() != 0 && string != null && string.length() != 0) {
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    if (curUserId == null || curUserId.length() == 0) {
                        c806920VeJ.LIZLLL("TabEdit", "[Bottom2TabReplace] tabChangeListener, from_top_bottom_replace uid is null or empty");
                    }
                    Keva keva = C973060bJt.LIZ;
                    Intrinsics.checkNotNull(curUserId);
                    C973060bJt.LIZIZ(Boolean.TRUE, curUserId, string);
                    MPFBottom2TabReplaceComponent mPFBottom2TabReplaceComponent = this.a;
                    mPFBottom2TabReplaceComponent.getClass();
                    if (!CommerceService.createICommerceServicebyMonsterPlugin(false).nativeMallPopupActive() && !((DialogShowingManager) mPFBottom2TabReplaceComponent.c.getValue()).isBottom2TabReplacePanelShowing(true)) {
                        FragmentActivity context = this.a.getActivity();
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                        if (bottomTabAbility != null) {
                            title = bottomTabAbility.getTitle(tabId);
                        } else {
                            title = null;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[Bottom2ReplacePopviewHelper] tryShowTopBottomReplaceBottomTipsPopView tabId ");
                        sb3.append(tabId);
                        sb3.append(", tabTitle ");
                        sb3.append(title);
                        c806920VeJ.LIZLLL("TabEdit", StringBuilderCache.release(sb3));
                        if (title != null && title.length() != 0) {
                            C1016780cSP c1016780cSP = (C1016780cSP) Bottom2TabEditSettings.LIZIZ.getValue();
                            if (c1016780cSP != null) {
                                anonymousClass0344LIZ = c1016780cSP.LIZ();
                            } else {
                                anonymousClass0344LIZ = null;
                            }
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            booleanRef.element = true;
                            if (anonymousClass0344LIZ != null) {
                                charSequenceRelease = C1016790cSQ.LIZ(context, anonymousClass0344LIZ, new C962400b2h(tabId), new InterfaceC1016820cST() { // from class: X.0cSM
                                    @Override // X.InterfaceC1016820cST
                                    public final void LIZ(String str4, String str5, String replaceType) {
                                        Intrinsics.checkNotNullParameter(replaceType, "replaceType");
                                        C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("[Bottom2ReplacePopviewHelper] tryShowTopBottomReplaceBottomTipsPopView onReplaceFail originText ");
                                        sb4.append(str4);
                                        sb4.append(", replaceText ");
                                        sb4.append(str5);
                                        sb4.append(", replaceType ");
                                        sb4.append(replaceType);
                                        c806920VeJ2.LIZLLL("TabEdit", StringBuilderCache.release(sb4));
                                        booleanRef.element = false;
                                    }
                                });
                            } else {
                                charSequenceRelease = null;
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("[Bottom2ReplacePopviewHelper] tryShowTopBottomReplaceBottomTipsPopView settingTipsText ");
                            sb4.append((Object) charSequenceRelease);
                            sb4.append(", canUse ");
                            sb4.append(booleanRef.element);
                            sb4.append(", settingsConfig ");
                            sb4.append(anonymousClass0344LIZ);
                            c806920VeJ.LIZLLL("TabEdit", StringBuilderCache.release(sb4));
                            if (!booleanRef.element || charSequenceRelease == null || charSequenceRelease.length() == 0) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(title);
                                sb5.append("到这里了，长按可编辑");
                                charSequenceRelease = StringBuilderCache.release(sb5);
                            }
                            if (Intrinsics.areEqual(tabId, "homepage_familiar")) {
                                str3 = "familiar_tab_exchange_bottom_bubble";
                            } else {
                                str3 = "mall_tab_exchange_bottom_bubble";
                            }
                            InterfaceC1005100c9Z interfaceC1005100c9Z = new InterfaceC1005100c9Z() { // from class: X.1BO4
                                @Override // X.InterfaceC1005100c9Z
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC1005100c9Z
                                public final void onDismiss() {
                                }

                                @Override // X.InterfaceC1005100c9Z
                                public final void onShow() {
                                    String str4 = tabId;
                                    String str5 = str3;
                                    Bottom2TabReplaceCheckHelper.Error error = Bottom2TabReplaceCheckHelper.Error.ERROR_BUBBLE_SHOW_SUCCESS;
                                    Bottom2TabReplaceCheckHelper.LIZIZ(0, error.getCode(), str4, "bottom", str5, error.getMessage());
                                }

                                @Override // X.InterfaceC1005100c9Z
                                public final void onFail(String failMessage) {
                                    Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                                    C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("[Bottom2ReplacePopviewHelper] tryShowTopBottomReplaceBottomTipsPopView onFail failMessage ");
                                    sb6.append(failMessage);
                                    c806920VeJ2.LIZLLL("TabEdit", StringBuilderCache.release(sb6));
                                    String str4 = tabId;
                                    String str5 = str3;
                                    Bottom2TabReplaceCheckHelper.Error error = Bottom2TabReplaceCheckHelper.Error.ERROR_BUBBLE_SHOW_FAIL;
                                    int code = error.getCode();
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append(error.getMessage());
                                    sb7.append(failMessage);
                                    Bottom2TabReplaceCheckHelper.LIZIZ(1, code, str4, "bottom", str5, StringBuilderCache.release(sb7));
                                }
                            };
                            C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                            if (mPFHomeTabBubbleAbility != null) {
                                C1022180cb7 c1022180cb7 = new C1022180cb7(tabId, charSequenceRelease.toString(), 5);
                                c1022180cb7.LJFF = tabId;
                                c1022180cb7.LIZIZ = str3;
                                c1022180cb7.LIZJ = 5;
                                c1022180cb7.LIZLLL = true;
                                c1022180cb7.LJIIJJI = 8;
                                c1022180cb7.LJIIL = null;
                                mPFHomeTabBubbleAbility.Cb0(c1022180cb7, interfaceC1005100c9Z);
                            }
                        }
                    }
                }
            }
        }
    };
    public final ACListenerS79S0100000_42 o = new ACListenerS79S0100000_42(this, 29);
    public final ACListenerS82S0100000_46 p = new ACListenerS82S0100000_46(this, 33);
    public final C1BO5 q = new InterfaceC1462105hA() { // from class: X.1BO5
        @Override // X.InterfaceC1462105hA
        public final void LIZ(C1462005h9 view) {
            String str;
            String str2;
            String str3;
            DuxTextView duxTextView;
            DuxTextView duxTextView2;
            C20640815j1 params;
            C20640815j1 params2;
            C20640815j1 params3;
            Intrinsics.checkNotNullParameter(view, "view");
            Pair<String, String> tabParam = view.getTabParam();
            String first = tabParam.getFirst();
            C1462205hB c1462205hB = this.LIZ.g;
            if (c1462205hB == null || (params3 = c1462205hB.getParams()) == null || (str = params3.LIZ) == null) {
                str = "";
            }
            C1462205hB c1462205hB2 = this.LIZ.g;
            if (c1462205hB2 == null || (params2 = c1462205hB2.getParams()) == null || (str2 = params2.LIZIZ) == null) {
                str2 = "";
            }
            C1462205hB c1462205hB3 = this.LIZ.g;
            if (c1462205hB3 == null || (params = c1462205hB3.getParams()) == null || (str3 = params.LIZJ) == null) {
                str3 = "";
            }
            C20640715j0.LIZ(first, "", str, str2, str3);
            if (!Intrinsics.areEqual(this.LIZ.j, tabParam.getFirst())) {
                this.LIZ.j = tabParam.getFirst();
                C1BO6 c1bo6 = (C1BO6) this.LIZ.k.getValue();
                String newTitle = tabParam.getSecond();
                c1bo6.getClass();
                Intrinsics.checkNotNullParameter(newTitle, "newTitle");
                Iterator it = ((ArrayList) c1bo6.LJIIIIZZ).iterator();
                while (it.hasNext()) {
                    ((Animator) it.next()).cancel();
                    it.remove();
                }
                Iterator it2 = ((ArrayList) c1bo6.LJIIIZ).iterator();
                while (it2.hasNext()) {
                    ((DynamicAnimation) it2.next()).cancel();
                    it2.remove();
                }
                if (c1bo6.LJII) {
                    duxTextView = c1bo6.LJFF;
                    duxTextView2 = c1bo6.LJI;
                } else {
                    duxTextView = c1bo6.LJI;
                    duxTextView2 = c1bo6.LJFF;
                }
                float height = c1bo6.LJ.getHeight();
                duxTextView.setRotation(0.0f);
                duxTextView.setAlpha(1.0f);
                duxTextView.setRotation(0.0f);
                duxTextView2.setText(newTitle);
                duxTextView2.setTranslationY(height);
                duxTextView2.setAlpha(0.0f);
                DynamicAnimation.ViewProperty viewProperty = DynamicAnimation.TRANSLATION_Y;
                SpringAnimation springAnimation = new SpringAnimation(duxTextView, viewProperty, height);
                springAnimation.setStartVelocity(0.0f);
                springAnimation.getSpring().setStiffness(300.0f);
                springAnimation.getSpring().setDampingRatio(0.5f);
                ((ArrayList) c1bo6.LJIIIZ).add(springAnimation);
                ObjectAnimator duration = ObjectAnimator.ofFloat(duxTextView, "alpha", 1.0f, 0.0f).setDuration(400L);
                Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                springAnimation.start();
                duration.start();
                SpringAnimation springAnimation2 = new SpringAnimation(duxTextView2, viewProperty, 0.0f);
                springAnimation2.setStartVelocity(0.0f);
                springAnimation2.getSpring().setStiffness(300.0f);
                springAnimation2.getSpring().setDampingRatio(0.5f);
                springAnimation2.start();
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(duxTextView2, "alpha", 0.0f, 1.0f).setDuration(400L);
                Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxTextView2, "rotation", -4.0f, 4.0f);
                objectAnimatorOfFloat.setDuration(200L);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setRepeatMode(2);
                objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(duration2).with(objectAnimatorOfFloat);
                animatorSet.start();
                ((ArrayList) c1bo6.LJIIIIZZ).add(animatorSet);
                ((ArrayList) c1bo6.LJIIIZ).add(springAnimation2);
                c1bo6.LJII = !c1bo6.LJII;
            }
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Bottom2TabReplace] onItemSelected id ");
            sb.append(tabParam.getFirst());
            sb.append(", name ");
            sb.append(tabParam.getSecond());
            c1btg.LIZLLL("TabEdit", StringBuilderCache.release(sb));
        }
    };

    static {
        ArrayList arrayList = new ArrayList(3);
        r = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(103, 0, State.ON_CONFIGURATION_CHANGED, false, "onConfigurationChanged"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return r;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFBottom2TabReplaceComponent";
    }

    @Override // X.C1BJL
    public final boolean onBackPressed() {
        return LLFZ(null, true);
    }

    public final void LLII() {
        if (((Boolean) HpSwitchAccountBottom2ReplaceDisableFix.LIZ.getValue()).booleanValue()) {
            return;
        }
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        boolean z = true;
        String id = (String) CollectionsKt___CollectionsKt.getOrNull(C2208461BOv.LIZIZ().LIZJ(), 1);
        if (id != null && id.length() != 0) {
            z = false;
        }
        if (z) {
            C1BTG.LIZIZ.LIZLLL("TabEdit", "[Bottom2TabReplace] registerBottom2TabReplaceListener curBottom2Tab is null or empty");
            return;
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Bottom2TabReplace] registerBottom2TabReplaceListener curBottom2Tab ");
        sb.append(id);
        c1btg.LIZLLL("TabEdit", StringBuilderCache.release(sb));
        C1BKP c1bkpLIZ = C858800Xfn.LIZ(id);
        C2208191BNu c2208191BNu = (C2208191BNu) this.b.getValue();
        c2208191BNu.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        c2208191BNu.LIZIZ = id;
        if (c1bkpLIZ != null) {
            c1bkpLIZ.LJFF((AbstractC2208801BQd) this.b.getValue());
        }
    }

    public final void LLIIII() {
        if (((Boolean) HpSwitchAccountBottom2ReplaceDisableFix.LIZ.getValue()).booleanValue()) {
            return;
        }
        String str = ((C2208191BNu) this.b.getValue()).LIZIZ;
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Bottom2TabReplace] unRegisterBottom2TabReplaceListener tabId ");
        sb.append(str);
        c1btg.LIZLLL("TabEdit", StringBuilderCache.release(sb));
        if (str.length() == 0) {
            return;
        }
        C1BKP c1bkpLIZ = C858800Xfn.LIZ(str);
        C2208191BNu c2208191BNu = (C2208191BNu) this.b.getValue();
        c2208191BNu.getClass();
        c2208191BNu.LIZIZ = "";
        if (c1bkpLIZ != null) {
            c1bkpLIZ.LIZJ((AbstractC2208801BQd) this.b.getValue());
        }
    }

    @Override // X.C1BJL
    public final void bk1(C1BJ3 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.d).add(interceptor);
    }

    @Override // X.C1BJL
    public final void g10(String str) {
        C1BTG.LIZIZ.LIZLLL("TabEdit", "[Bottom2TabReplace] tryDismissBottom2TabReplacePanel");
        LLFZ(str, true);
    }

    @Override // X.C1BJL
    public final void xG0(C1BJ3 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.d).remove(interceptor);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(C1BJL.class, this, activity);
    }

    @Override // X.C1BJL
    public final void Li0(final C20640815j1 params) {
        Pair<Boolean, String> pairLIZ;
        boolean z;
        Triple triple;
        DragType dragTypeLJIIL;
        String str;
        boolean zJg0;
        String string;
        String string2;
        int measuredHeight;
        String str2;
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        ViewTreeObserver viewTreeObserver;
        View view;
        View contentView;
        AnonymousClass0344 anonymousClass0344LIZIZ;
        CharSequence charSequenceLIZ;
        AnonymousClass0344 anonymousClass0344LIZJ;
        CharSequence charSequenceLIZ2;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(params, "params");
        C1BTG c1btg = C1BTG.LIZIZ;
        c1btg.LIZLLL("TabEdit", "[Bottom2TabReplace] tryShowBottom2TabReplacePanel start");
        if (!AccountProxyService.userService().isLogin()) {
            c1btg.LJIIIIZZ("TabEdit", "[Bottom2TabReplace] tryShowBottom2TabReplacePanel user not login");
            return;
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "0";
        }
        if (!Intrinsics.areEqual(C2208461BOv.LJ, curUserId)) {
            c1btg.LIZLLL("TabEdit", "[MFEditPanel] tryShowEditPanel render data is not current user");
            return;
        }
        if (!C1BP6.LIZIZ.LIZIZ()) {
            c1btg.LIZLLL("TabEdit", "[Bottom2TabReplace] tryShowBottom2TabReplacePanel not support bottom 2 replace");
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.d);
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                pairLIZ = ((InterfaceC497780JXh) it.next()).LIZ();
                if (!pairLIZ.getFirst().booleanValue()) {
                    break;
                }
            } else {
                pairLIZ = TuplesKt.to(Boolean.TRUE, "check suc");
                break;
            }
        }
        if (!pairLIZ.getFirst().booleanValue()) {
            C1BTG c1btg2 = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Bottom2TabReplace] tryShowBottom2TabReplacePanel intercepted by interceptor, message ");
            sb.append(pairLIZ.getSecond());
            c1btg2.LIZLLL("TabEdit", StringBuilderCache.release(sb));
            return;
        }
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        InterfaceC2208311BOg interfaceC2208311BOgLIZIZ = C2208461BOv.LIZIZ();
        List<String> listLJIILIIL = interfaceC2208311BOgLIZIZ.LJIILIIL();
        if (listLJIILIIL != null && !listLJIILIIL.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        ViewGroup viewGroup = null;
        if (z) {
            HomeTabDataVerifyResult homeTabDataVerifyResult = HomeTabDataVerifyResult.BOTTOM_2_REPLACEABLE_TABS_EMPTY;
            triple = new Triple(1, Integer.valueOf(homeTabDataVerifyResult.getCode()), homeTabDataVerifyResult.getMessage());
        } else if (listLJIILIIL.size() < 2) {
            HomeTabDataVerifyResult homeTabDataVerifyResult2 = HomeTabDataVerifyResult.BOTTOM_2_REPLACEABLE_TABS_LESS_THAN_2;
            triple = new Triple(1, Integer.valueOf(homeTabDataVerifyResult2.getCode()), homeTabDataVerifyResult2.getMessage());
        } else if (listLJIILIIL.size() != CollectionsKt___CollectionsKt.toSet(listLJIILIIL).size()) {
            HomeTabDataVerifyResult homeTabDataVerifyResult3 = HomeTabDataVerifyResult.BOTTOM_2_REPLACEABLE_TABS_DUPLICATE;
            triple = new Triple(1, Integer.valueOf(homeTabDataVerifyResult3.getCode()), homeTabDataVerifyResult3.getMessage());
        } else {
            Iterator<T> it2 = listLJIILIIL.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (!C1BOT.LIZJ((String) it2.next())) {
                        HomeTabDataVerifyResult homeTabDataVerifyResult4 = HomeTabDataVerifyResult.BOTTOM_2_REPLACEABLE_TABS_NOT_SUPPORT;
                        triple = new Triple(1, Integer.valueOf(homeTabDataVerifyResult4.getCode()), homeTabDataVerifyResult4.getMessage());
                        break;
                    }
                } else {
                    List<String> listLIZJ = interfaceC2208311BOgLIZIZ.LIZJ();
                    List<String> listLIZLLL = interfaceC2208311BOgLIZIZ.LIZLLL();
                    Iterator<T> it3 = listLJIILIIL.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Object next = it3.next();
                            if (!listLIZJ.contains(next) && !listLIZLLL.contains(next)) {
                                HomeTabDataVerifyResult homeTabDataVerifyResult5 = HomeTabDataVerifyResult.BOTTOM_2_REPLACEABLE_TABS_NOT_EXIST;
                                triple = new Triple(1, Integer.valueOf(homeTabDataVerifyResult5.getCode()), homeTabDataVerifyResult5.getMessage());
                                break;
                            }
                        } else {
                            Object orNull = CollectionsKt___CollectionsKt.getOrNull(listLIZJ, 1);
                            if (orNull == null) {
                                HomeTabDataVerifyResult homeTabDataVerifyResult6 = HomeTabDataVerifyResult.BOTTOM_TAB_SIZE_INVALID;
                                triple = new Triple(1, Integer.valueOf(homeTabDataVerifyResult6.getCode()), homeTabDataVerifyResult6.getMessage());
                            } else if (!listLJIILIIL.contains(orNull)) {
                                HomeTabDataVerifyResult homeTabDataVerifyResult7 = HomeTabDataVerifyResult.BOTTOM_2_REPLACEABLE_TABS_NO_BOTTOM_2_TAB;
                                triple = new Triple(1, Integer.valueOf(homeTabDataVerifyResult7.getCode()), homeTabDataVerifyResult7.getMessage());
                            } else {
                                Iterator<T> it4 = listLJIILIIL.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        Object next2 = it4.next();
                                        if (listLIZJ.contains(next2) && !Intrinsics.areEqual(next2, orNull)) {
                                            HomeTabDataVerifyResult homeTabDataVerifyResult8 = HomeTabDataVerifyResult.BOTTOM_2_REPLACEABLE_TABS_IN_BOTTOM_TAB_NOT_2_TAB;
                                            triple = new Triple(1, Integer.valueOf(homeTabDataVerifyResult8.getCode()), homeTabDataVerifyResult8.getMessage());
                                            break;
                                        }
                                    } else {
                                        for (String str3 : listLJIILIIL) {
                                            if (listLIZLLL.contains(str3)) {
                                                C2208231BNy c2208231BNyLJIIJJI = interfaceC2208311BOgLIZIZ.LJIIJJI(str3);
                                                if (c2208231BNyLJIIJJI != null) {
                                                    dragTypeLJIIL = c2208231BNyLJIIJJI.LJIIL();
                                                } else {
                                                    dragTypeLJIIL = null;
                                                }
                                                if (dragTypeLJIIL != DragType.LIMITED && (c2208231BNyLJIIJJI == null || !c2208231BNyLJIIJJI.LJIILJJIL())) {
                                                    HomeTabDataVerifyResult homeTabDataVerifyResult9 = HomeTabDataVerifyResult.BOTTOM_2_REPLACEABLE_TABS_TAB_NOT_DRAGGABLE;
                                                    triple = new Triple(1, Integer.valueOf(homeTabDataVerifyResult9.getCode()), homeTabDataVerifyResult9.getMessage());
                                                    break;
                                                }
                                            }
                                        }
                                        C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
                                        String strLJ = C2208461BOv.LJ("homepage_home", true);
                                        if (strLJ != null && strLJ.length() != 0 && listLJIILIIL.contains(strLJ)) {
                                            HomeTabDataVerifyResult homeTabDataVerifyResult10 = HomeTabDataVerifyResult.BOTTOM_2_REPLACEABLE_TABS_LANDING_OR_MAIN_TAB;
                                            triple = new Triple(1, Integer.valueOf(homeTabDataVerifyResult10.getCode()), homeTabDataVerifyResult10.getMessage());
                                        } else {
                                            String strLIZLLL2 = C2208461BOv.LIZLLL("homepage_home");
                                            if (strLIZLLL2 != null && strLIZLLL2.length() != 0 && listLJIILIIL.contains(strLIZLLL2)) {
                                                HomeTabDataVerifyResult homeTabDataVerifyResult11 = HomeTabDataVerifyResult.BOTTOM_2_REPLACEABLE_TABS_LANDING_OR_MAIN_TAB;
                                                triple = new Triple(1, Integer.valueOf(homeTabDataVerifyResult11.getCode()), homeTabDataVerifyResult11.getMessage());
                                            } else {
                                                HomeTabDataVerifyResult homeTabDataVerifyResult12 = HomeTabDataVerifyResult.SUCCESS;
                                                triple = new Triple(0, Integer.valueOf(homeTabDataVerifyResult12.getCode()), homeTabDataVerifyResult12.getMessage());
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (((Number) triple.getFirst()).intValue() != 0) {
            C1BTG c1btg3 = C1BTG.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Bottom2TabReplace] tryShowBottom2TabReplacePanel verify err result ");
            sb2.append(triple);
            c1btg3.LIZLLL("TabEdit", StringBuilderCache.release(sb2));
            Bottom2TabReplaceCheckHelper.LIZJ(((Number) triple.getFirst()).intValue(), ((Number) triple.getSecond()).intValue(), params.LIZJ, params.LIZ, (String) triple.getThird());
            return;
        }
        C2208461BOv c2208461BOv3 = C2208461BOv.LIZ;
        List<String> listLJIILIIL2 = C2208461BOv.LIZIZ().LJIILIIL();
        if (listLJIILIIL2 == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(C2208461BOv.LIZIZ().LIZJ(), 1)) == null) {
            return;
        }
        this.a = new C2208371BOm(new C781740Uen("edit_top", null, 2));
        ArrayList arrayList2 = new ArrayList();
        for (String str4 : listLJIILIIL2) {
            C2208371BOm c2208371BOm = this.a;
            if (c2208371BOm != null && (strLIZLLL = c2208371BOm.LIZLLL(str4)) != null && strLIZLLL.length() != 0) {
                arrayList2.add(TuplesKt.to(str4, strLIZLLL));
            } else {
                C1BTG c1btg4 = C1BTG.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[Bottom2TabReplace] showBottom2TabReplacePanel tab name is null for tabId: ");
                sb3.append(str4);
                c1btg4.LIZLLL("TabEdit", StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("tab name is null for tabId: ");
                sb4.append(str4);
                Bottom2TabReplaceCheckHelper.LIZJ(2, 0, params.LIZJ, params.LIZ, StringBuilderCache.release(sb4));
                return;
            }
        }
        if (((DialogShowingManager) this.c.getValue()).isBottom2TabReplacePanelShowing(true)) {
            C1BTG.LIZIZ.LIZLLL("TabEdit", "[Bottom2TabReplace] showBottom2TabReplacePanel isBottom2TabReplacePanelShowing = true");
            Bottom2TabReplaceCheckHelper.LIZJ(3, 0, params.LIZJ, params.LIZ, "isBottom2TabReplacePanelShowing = true");
            return;
        }
        Bottom2TabReplaceCheckHelper.LIZJ(0, 0, params.LIZJ, params.LIZ, "");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            zJg0 = bottomTabAbility.jg0();
        } else {
            zJg0 = true;
        }
        C1462205hB c1462205hB = new C1462205hB(params, getActivity());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1462205hB, layoutParams);
        Lazy lazy = Bottom2TabEditSettings.LIZIZ;
        C1016780cSP c1016780cSP = (C1016780cSP) lazy.getValue();
        if (c1016780cSP == null || (anonymousClass0344LIZJ = c1016780cSP.LIZJ()) == null || (charSequenceLIZ2 = C1016790cSQ.LIZ(getActivity(), anonymousClass0344LIZJ, null, null)) == null || (string = charSequenceLIZ2.toString()) == null || string.length() == 0) {
            string = "设置导航第二个位置";
        }
        C1016780cSP c1016780cSP2 = (C1016780cSP) lazy.getValue();
        if (c1016780cSP2 == null || (anonymousClass0344LIZIZ = c1016780cSP2.LIZIZ()) == null || (charSequenceLIZ = C1016790cSQ.LIZ(getActivity(), anonymousClass0344LIZIZ, null, null)) == null || (string2 = charSequenceLIZ.toString()) == null || string2.length() == 0) {
            string2 = "确认";
        }
        c1462205hB.setTitle(string);
        c1462205hB.setConfirmText(string2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1462205hB, new View.OnClickListener() { // from class: X.04gp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1205204gp.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1205204gp viewOnClickListenerC1205204gp, View view2) {
                String simpleName;
                viewOnClickListenerC1205204gp.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(System.currentTimeMillis());
                        sb5.append(",2,");
                        sb5.append(viewOnClickListenerC1205204gp.toString());
                        sb5.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb5.append(simpleName);
                        sb5.append(',');
                        sb5.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb5.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.edi.edi9.MPFBottom2TabReplaceComponent$showBottom2TabReplacePanel$1$1", "com_ss_android_ugc_aweme_homepage_edit_editpanel_MPFBottom2TabReplaceComponent$showBottom2TabReplacePanel$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        c1462205hB.setOnCloseClickListener(this.o);
        c1462205hB.setOnConfirmButtonClickListener(this.p);
        c1462205hB.setOnItemSelectListener(this.q);
        c1462205hB.setItems(arrayList2);
        c1462205hB.D1(zJg0);
        c1462205hB.j.setEnabled(false);
        Iterator it5 = ((ArrayList) c1462205hB.b).iterator();
        while (it5.hasNext()) {
            C1462005h9 c1462005h9 = (C1462005h9) it5.next();
            if (Intrinsics.areEqual(c1462005h9.getTabParam().getFirst(), str)) {
                c1462005h9.setItemSelected(true);
                c1462205hB.k = str;
            } else {
                c1462005h9.setItemSelected(false);
            }
        }
        this.i = str;
        this.j = str;
        this.g = c1462205hB;
        FrameLayout frameLayout = new FrameLayout(getActivity());
        frameLayout.setBackground(new ColorDrawable(0));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 80;
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null && (contentView = bottomTabAbility2.getContentView()) != null) {
            measuredHeight = contentView.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        layoutParams2.bottomMargin = measuredHeight;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
        if (zJg0) {
            str2 = "#4D000000";
        } else {
            str2 = "#80000000";
        }
        frameLayout.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2)));
        frameLayout.addView(this.g);
        Fragment fragment = getFragment();
        if (fragment != null && (view = fragment.getView()) != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qd__res_0x7f0a6d04);
        }
        FrameLayout frameLayout2 = this.h;
        if (frameLayout2 != null) {
            ViewExtensionsKt.LJIIIZ(frameLayout2);
        }
        FrameLayout frameLayout3 = new FrameLayout(getActivity());
        this.h = frameLayout3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, new FrameLayout.LayoutParams(-1, -1));
        frameLayout3.setBackground(new ColorDrawable(0));
        frameLayout3.addView(frameLayout);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout3, new ACListenerS79S0100000_42(this, 30));
        C1462205hB c1462205hB2 = this.g;
        if (c1462205hB2 != null) {
            c1462205hB2.setAlpha(0.0f);
        }
        C1462205hB c1462205hB3 = this.g;
        if (c1462205hB3 != null && (viewTreeObserver = c1462205hB3.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1BNt
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    String strCurrentShowTab;
                    ((DialogShowingManager) this.a.c.getValue()).setBottom2TabReplacePanelShowing(true);
                    C20640815j1 c20640815j1 = params;
                    String enterFrom = c20640815j1.LIZ;
                    String enterMethod = c20640815j1.LIZIZ;
                    String tabId = c20640815j1.LIZJ;
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                    eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
                    eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_tab_edit_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceMobHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceMobHelper", "mobBottom2TabEditPanelShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                    IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
                    String strCurrentShowTab2 = null;
                    if (bottomTabAbility3 != null) {
                        strCurrentShowTab = bottomTabAbility3.currentShowTab();
                    } else {
                        strCurrentShowTab = null;
                    }
                    if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                        if (topTabAbility != null) {
                            strCurrentShowTab2 = topTabAbility.currentShowTab(true);
                        }
                    } else {
                        strCurrentShowTab2 = strCurrentShowTab;
                    }
                    CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "Bottom2TabReplace");
                    cleanModeCommand.LIZLLL();
                    cleanModeCommand.LIZIZ();
                    cleanModeCommand.LIZ();
                    CleanModeService.INSTANCE.toggleCleanMode(this.a.getFragment(), strCurrentShowTab2, cleanModeCommand);
                    C2266561Dgp.LIZ.getClass();
                    C2266561Dgp.LJFF();
                    DuxPopupNotice.Companion.getClass();
                    DuxPopupNotice.Companion.LIZ();
                    C1462205hB c1462205hB4 = this.a.g;
                    if (c1462205hB4 == null) {
                        C1BTG.LIZIZ.LIZLLL("TabEdit", "[Bottom2TabReplace] showBottom2TabReplacePanel panel onGlobalLayout curPanel is null!");
                        return;
                    }
                    IHomeBottomTabAbility bottomTabAbility4 = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility4 != null) {
                        String str5 = this.a.i;
                        Intrinsics.checkNotNull(str5);
                        bottomTabAbility4.ZD0(str5, (C1FJ0) this.a.k.getValue(), 5);
                    }
                    C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                    if (mPFHomeTabBubbleAbility != null) {
                        mPFHomeTabBubbleAbility.rS0(true);
                    }
                    float height = c1462205hB4.getHeight();
                    C1BTG c1btg5 = C1BTG.LIZIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[Bottom2TabReplace] showBottom2TabReplacePanel panel onGlobalLayout height ");
                    sb5.append(height);
                    c1btg5.LIZLLL("TabEdit", StringBuilderCache.release(sb5));
                    ViewTreeObserver viewTreeObserver2 = c1462205hB4.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1462205hB4, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat.setDuration(260L);
                    objectAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.0f, 0.4f, 0.2f, 1.0f));
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c1462205hB4, "translationY", height, 0.0f);
                    objectAnimatorOfFloat2.setDuration(260L);
                    objectAnimatorOfFloat2.setInterpolator(new InterpolatorC699100RNp(0.0f, 0.4f, 0.2f, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat);
                    animatorSet.start();
                    C1BP6.LIZIZ.LIZ();
                }
            });
        }
        if (viewGroup != null) {
            viewGroup.addView(this.h);
        }
        C1462205hB c1462205hB4 = this.g;
        if (c1462205hB4 != null) {
            IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility3 != null && bottomTabAbility3.jg0() && C218300m2.LIZ) {
                int i = C14HE.LJIIL;
                if (!C920003bv.LIZ.LJJ() && bottomTabAbility3 != null) {
                    bottomTabAbility3.c40("homepage_bottom_2_tab_replace", true);
                }
            }
            IHomeBottomTabAbility bottomTabAbility4 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility4 != null && (viewModel = bottomTabAbility4.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
                Object context = c1462205hB4.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveData.observe((LifecycleOwner) context, c1462205hB4.l);
            }
        }
        C1BTG.LIZIZ.LIZLLL("TabEdit", "[Bottom2TabReplace] showBottom2TabReplacePanel show panel " + this.g + ", panelContainer " + frameLayout + ", panelBgView " + this.h + ", containView " + viewGroup);
    }

    public final boolean LLFZ(String str, boolean z) {
        String strCurrentShowTab;
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        String str2 = str;
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Bottom2TabReplace] closePanel panel ");
        sb.append(this.g);
        c1btg.LIZLLL("TabEdit", StringBuilderCache.release(sb));
        C1462205hB c1462205hB = this.g;
        if (c1462205hB == null) {
            return false;
        }
        this.g = null;
        C1BP6.LIZIZ.LJ();
        if (str2 == null) {
            str2 = "";
        }
        String enterFrom = c1462205hB.getParams().LIZ;
        String enterMethod = c1462205hB.getParams().LIZIZ;
        String tabId = c1462205hB.getParams().LIZJ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("close_reason", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_tab_edit_panel_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceMobHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceMobHelper", "mobBottom2TabEditPanelClose", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.rS0(false);
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab(true);
            } else {
                strCurrentShowTab = null;
            }
        }
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "Bottom2TabReplace");
        cleanModeCommand.LIZLLL();
        cleanModeCommand.LIZIZ();
        cleanModeCommand.LIZ();
        CleanModeService.INSTANCE.toggleCleanMode(getFragment(), strCurrentShowTab, cleanModeCommand.LJ());
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null) {
            String str3 = this.i;
            Intrinsics.checkNotNull(str3);
            bottomTabAbility2.ZD0(str3, null, 5);
        }
        ((DialogShowingManager) this.c.getValue()).setBottom2TabReplacePanelShowing(false);
        IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility3 != null && bottomTabAbility3.jg0() && C218300m2.LIZ) {
            int i = C14HE.LJIIL;
            if (!C920003bv.LIZ.LJJ() && bottomTabAbility3 != null) {
                bottomTabAbility3.c40("homepage_bottom_2_tab_replace", false);
            }
        }
        IHomeBottomTabAbility bottomTabAbility4 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility4 != null && (viewModel = bottomTabAbility4.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.removeObserver(c1462205hB.l);
        }
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1462205hB, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(160L);
            objectAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.3f, 0.0f, 0.9f, 0.6f));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c1462205hB, "translationY", 0.0f, c1462205hB.getHeight());
            objectAnimatorOfFloat2.setDuration(160L);
            objectAnimatorOfFloat2.setInterpolator(new InterpolatorC699100RNp(0.3f, 0.0f, 0.9f, 0.6f));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0kZ2
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    FrameLayout frameLayout = this.a.h;
                    if (frameLayout != null) {
                        ViewExtensionsKt.LJIIIZ(frameLayout);
                    }
                    this.a.h = null;
                }
            });
            animatorSet.start();
            return true;
        }
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            ViewExtensionsKt.LJIIIZ(frameLayout);
        }
        this.h = null;
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.1BNx, com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.1BNv, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C1BTG c1btg = C1BTG.LIZIZ;
            c1btg.LIZLLL("TabEdit", "[Bottom2TabReplace] onViewCreated");
            LLII();
            if (((Boolean) HpSwitchAccountBottom2ReplaceDisableFix.LIZ.getValue()).booleanValue()) {
                C565630M0g c565630M0g = AbstractC21647719h2.w;
                FragmentActivity activity = getActivity();
                c565630M0g.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
                Fragment owner = getFragment();
                Intrinsics.checkNotNull(owner);
                AObserverS273S0100000_46 aObserverS273S0100000_46 = new AObserverS273S0100000_46(this, 23);
                abstractC21647719h2LIZ.getClass();
                Intrinsics.checkNotNullParameter(owner, "owner");
                abstractC21647719h2LIZ.f.observe(owner, aObserverS273S0100000_46);
            }
            c1btg.LIZLLL("TabEdit", "[Bottom2TabReplace] addMultiTabsUpdateListener");
            ?? r0 = new C1360100lO9() { // from class: X.1BNx
                @Override // com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent
                public final void LIZ(MultiTabChangeEvent.Reason reason, C781740Uen params) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    Intrinsics.checkNotNullParameter(params, "params");
                    C1BTG c1btg2 = C1BTG.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[Bottom2TabReplace] onChange reason ");
                    sb.append(reason);
                    c1btg2.LIZLLL("TabEdit", StringBuilderCache.release(sb));
                    this.LIZ.LLIIII();
                    this.LIZ.LLII();
                }
            };
            this.e = r0;
            Intrinsics.checkNotNull(r0);
            C2208361BOl.LIZ(r0);
            c1btg.LIZLLL("TabEdit", "[Bottom2TabReplace] addHomeTabDataCheckListener");
            ?? r1 = new InterfaceC1095110eUk() { // from class: X.1BNv
                @Override // X.InterfaceC1095110eUk
                public final void LIZ(List<String> oldTopTabIdList, List<String> oldBottomTabIdList) {
                    Intrinsics.checkNotNullParameter(oldTopTabIdList, "oldTopTabIdList");
                    Intrinsics.checkNotNullParameter(oldBottomTabIdList, "oldBottomTabIdList");
                    C1BTG c1btg2 = C1BTG.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[Bottom2TabReplace] doCheck oldTopTabIdList ");
                    sb.append(oldTopTabIdList);
                    sb.append(", oldBottomTabIdList ");
                    sb.append(oldBottomTabIdList);
                    c1btg2.LIZLLL("TabEdit", StringBuilderCache.release(sb));
                    C2208461BOv c2208461BOv = C2208461BOv.LIZ;
                    List<String> listLIZLLL = C2208461BOv.LIZIZ().LIZLLL();
                    List<String> listLIZJ = C2208461BOv.LIZIZ().LIZJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[Bottom2TabReplaceCheckHelper] checkTabDataAfterTabRebuild nowTopTabIdList ");
                    sb2.append(listLIZLLL);
                    sb2.append(", nowBottomTabIdList ");
                    sb2.append(listLIZJ);
                    c1btg2.LIZLLL("TabEdit", StringBuilderCache.release(sb2));
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLIZJ) {
                        if (!linkedHashSet.contains(obj)) {
                            linkedHashSet.add(obj);
                        } else {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        C1BTG c1btg3 = C1BTG.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[Bottom2TabReplaceCheckHelper] checkTabDataAfterTabRebuild bottomDuplicateTabList ");
                        sb3.append(arrayList);
                        c1btg3.LIZLLL("TabEdit", StringBuilderCache.release(sb3));
                        Bottom2TabReplaceCheckHelper.LIZ(1, arrayList.toString(), "", "");
                        return;
                    }
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listLIZLLL) {
                        if (!linkedHashSet2.contains(obj2)) {
                            linkedHashSet2.add(obj2);
                        } else {
                            arrayList2.add(obj2);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        C1BTG c1btg4 = C1BTG.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[Bottom2TabReplaceCheckHelper] checkTabDataAfterTabRebuild topDuplicateTabList ");
                        sb4.append(arrayList2);
                        c1btg4.LIZLLL("TabEdit", StringBuilderCache.release(sb4));
                        Bottom2TabReplaceCheckHelper.LIZ(2, arrayList2.toString(), "", "");
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : listLIZLLL) {
                        if (linkedHashSet.contains(obj3)) {
                            arrayList3.add(obj3);
                        }
                    }
                    for (Object obj4 : listLIZJ) {
                        if (linkedHashSet2.contains(obj4)) {
                            arrayList3.add(obj4);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        C1BTG c1btg5 = C1BTG.LIZIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("[Bottom2TabReplaceCheckHelper] checkTabDataAfterTabRebuild bottomTopDuplicateTabList ");
                        sb5.append(arrayList3);
                        c1btg5.LIZLLL("TabEdit", StringBuilderCache.release(sb5));
                        Bottom2TabReplaceCheckHelper.LIZ(3, arrayList3.toString(), "", "");
                        return;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj5 : oldTopTabIdList) {
                        if (!linkedHashSet2.contains(obj5) && !linkedHashSet.contains(obj5)) {
                            arrayList4.add(obj5);
                        }
                    }
                    for (Object obj6 : oldBottomTabIdList) {
                        if (!linkedHashSet2.contains(obj6) && !linkedHashSet.contains(obj6)) {
                            arrayList4.add(obj6);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        C1BTG c1btg6 = C1BTG.LIZIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("[Bottom2TabReplaceCheckHelper] checkTabDataAfterTabRebuild lostTabIdList ");
                        sb6.append(arrayList4);
                        c1btg6.LIZLLL("TabEdit", StringBuilderCache.release(sb6));
                        Bottom2TabReplaceCheckHelper.LIZ(4, "", arrayList4.toString(), "");
                        return;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj7 : listLIZJ) {
                        if (!oldBottomTabIdList.contains(obj7) && !oldTopTabIdList.contains(obj7)) {
                            arrayList5.add(obj7);
                        }
                    }
                    for (Object obj8 : listLIZLLL) {
                        if (!oldBottomTabIdList.contains(obj8) && !oldTopTabIdList.contains(obj8)) {
                            arrayList5.add(obj8);
                        }
                    }
                    if (!(!arrayList5.isEmpty())) {
                        return;
                    }
                    C1BTG c1btg7 = C1BTG.LIZIZ;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("[Bottom2TabReplaceCheckHelper] checkTabDataAfterTabRebuild increaseTabIdList ");
                    sb7.append(arrayList5);
                    c1btg7.LIZLLL("TabEdit", StringBuilderCache.release(sb7));
                    Bottom2TabReplaceCheckHelper.LIZ(5, "", "", arrayList5.toString());
                }
            };
            this.f = r1;
            Intrinsics.checkNotNull(r1);
            ((ArrayList) C2208361BOl.LIZIZ).add(r1);
            c1btg.LIZLLL("TabEdit", "[Bottom2TabReplace] addLoginOrLoginOurListener");
            AccountProxyService.get().addLoginOrLogoutListener(this.l);
            c1btg.LIZLLL("TabEdit", "[Bottom2TabReplace] addLoginOrOutHotSwitchListener");
            C1BPH.LIZJ.LIZJ(this.f10365m);
            TabChangeServiceImpl.LIZJ().LIZ(getActivity()).x7(this.n);
            return;
        }
        if (i == 102) {
            C1BTG.LIZIZ.LIZLLL("TabEdit", "[Bottom2TabReplace] onDestroy");
            LLFZ(null, true);
            this.a = null;
            LLIIII();
            C2208221BNx c2208221BNx = this.e;
            if (c2208221BNx != null) {
                C2208361BOl.LJI(c2208221BNx);
            }
            C2208211BNw c2208211BNw = this.l;
            if (c2208211BNw != null) {
                AccountProxyService.get().removeLoginOrLogoutListener(c2208211BNw);
            }
            C975560bNv c975560bNv = this.f10365m;
            if (c975560bNv != null) {
                C1BPH.LIZJ.LJ(c975560bNv);
            }
            C2208201BNv c2208201BNv = this.f;
            if (c2208201BNv != null) {
                List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
                ((ArrayList) C2208361BOl.LIZIZ).remove(c2208201BNv);
            }
            C1016770cSO c1016770cSO = this.n;
            if (c1016770cSO != null) {
                TabChangeServiceImpl.LIZJ().LIZ(getActivity()).Wh(c1016770cSO);
                return;
            }
            return;
        }
        if (i == 103) {
            LLFZ(null, true);
        }
    }
}
