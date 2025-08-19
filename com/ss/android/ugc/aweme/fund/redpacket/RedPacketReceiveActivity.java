package com.ss.android.ugc.aweme.fund.redpacket;

import X.AbstractC2184481AUp;
import X.C0MRZ;
import X.C1298230jmM;
import X.C1298250jmO;
import X.C1754270vdu;
import X.C1AYC;
import X.C1AYX;
import X.C1AYY;
import X.C2184441AUl;
import X.C2184471AUo;
import X.C2184541AUv;
import X.C2184571AUy;
import X.C2185381AYb;
import X.C2185461AYj;
import X.C2185471AYk;
import X.C568800MCl;
import X.InterfaceC1297890jlo;
import android.content.Intent;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType;
import com.ss.android.ugc.aweme.fund.redpacket.model.FavourRpEffectInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenMode;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketNormalOpenPanel;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketOverDuePanel;
import com.ss.android.ugc.aweme.fund.redpacket.panel.SpecialCoverOpenPanel;
import com.ss.android.ugc.aweme.fund.redpacket.panel.SpringFaceToFaceOverPanel;
import com.ss.android.ugc.aweme.fund.redpacket.panel.SpringRedPacketAudioOpenPanel;
import com.ss.android.ugc.aweme.fund.redpacket.panel.SpringRedPacketCommandOpenPanel;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketDetailViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOpenViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOverDueViewModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS319S0300000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public class RedPacketReceiveActivity extends BaseImSlideActivity implements C1AYC {
    public static C2185381AYb n;
    public C2185381AYb e;
    public AbstractC2184481AUp f;
    public float k;
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 476));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 474));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 477));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 473));
    public final C2185461AYj l = new C2185461AYj();

    /* renamed from: m, reason: collision with root package name */
    public PanelType f10272m = PanelType.UNINITIALIZED;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "red_packet_receive";
    }

    @Override // X.C1AYC
    public final View f3() {
        return _$_findCachedViewById(R.id._0zy_res_0x7f0aaf8e);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        n = null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PanelType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PanelType[] $VALUES;
        public static final PanelType DETAIL;
        public static final PanelType FACE_TO_FACE_OPEN;
        public static final PanelType FACE_TO_FACE_OVER;
        public static final PanelType OPEN;
        public static final PanelType OVER_DUE;
        public static final PanelType PREVIEW_OPEN;
        public static final PanelType SPECIAL_OPEN;
        public static final PanelType UNINITIALIZED;

        public static EnumEntries<PanelType> getEntries() {
            return $ENTRIES;
        }

        public static PanelType[] values() {
            return (PanelType[]) $VALUES.clone();
        }

        static {
            PanelType panelType = new PanelType("UNINITIALIZED", 0);
            UNINITIALIZED = panelType;
            PanelType panelType2 = new PanelType("OPEN", 1);
            OPEN = panelType2;
            PanelType panelType3 = new PanelType("OVER_DUE", 2);
            OVER_DUE = panelType3;
            PanelType panelType4 = new PanelType("SPECIAL_OPEN", 3);
            SPECIAL_OPEN = panelType4;
            PanelType panelType5 = new PanelType("DETAIL", 4);
            DETAIL = panelType5;
            PanelType panelType6 = new PanelType("FACE_TO_FACE_OPEN", 5);
            FACE_TO_FACE_OPEN = panelType6;
            PanelType panelType7 = new PanelType("FACE_TO_FACE_OVER", 6);
            FACE_TO_FACE_OVER = panelType7;
            PanelType panelType8 = new PanelType("PREVIEW_OPEN", 7);
            PREVIEW_OPEN = panelType8;
            PanelType[] panelTypeArr = {panelType, panelType2, panelType3, panelType4, panelType5, panelType6, panelType7, panelType8};
            $VALUES = panelTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(panelTypeArr);
        }

        public static PanelType valueOf(String str) {
            return (PanelType) Enum.valueOf(PanelType.class, str);
        }

        public PanelType(String str, int i) {
        }
    }

    public RedPacketDetailViewModel Y3() {
        return (RedPacketDetailViewModel) this.h.getValue();
    }

    public RedPacketOpenViewModel Z3() {
        return (RedPacketOpenViewModel) this.g.getValue();
    }

    public RedPacketOverDueViewModel a4() {
        return (RedPacketOverDueViewModel) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        AbstractC2184481AUp abstractC2184481AUp = this.f;
        if (abstractC2184481AUp != null && abstractC2184481AUp.LJIILLIIL()) {
            return;
        }
        closePanel();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        AbstractC2184481AUp abstractC2184481AUp = this.f;
        if (abstractC2184481AUp != null) {
            abstractC2184481AUp.LJIILJJIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.red20", "com_ss_android_ugc_aweme_fund_redpacket_RedPacketReceiveActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C1AYC
    public final void B2() {
        C0MRZ.LIZJ("RedPacketReceiveActivity", "closePanelNoAnim");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.k46);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        CJPayKotlinExtensionsKt.postDelaySafely(this, new ALambdaS877S0100000_46(this, 472), 500L);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        PanelType panelTypeLJIIJJI;
        super.finish();
        C2185461AYj c2185461AYj = this.l;
        if (c2185461AYj.LIZ) {
            if (c2185461AYj.LIZJ == null) {
                c2185461AYj.LIZJ = new C2185471AYk(c2185461AYj);
            }
            AudioManager audioManager = c2185461AYj.LIZIZ;
            if (audioManager != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager, c2185461AYj.LIZJ);
            }
            c2185461AYj.LIZ = false;
        }
        AbstractC2184481AUp abstractC2184481AUp = this.f;
        if (abstractC2184481AUp != null) {
            panelTypeLJIIJJI = abstractC2184481AUp.LJIIJJI();
        } else {
            panelTypeLJIIJJI = null;
        }
        if (d4(panelTypeLJIIJJI)) {
            overridePendingTransition(0, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean useNewActivityInOutAnimation() {
        PanelType panelTypeJ4;
        AbstractC2184481AUp abstractC2184481AUp = this.f;
        if (abstractC2184481AUp == null || (panelTypeJ4 = abstractC2184481AUp.LJIIJJI()) == null) {
            panelTypeJ4 = j4(n);
        }
        if (super.useNewActivityInOutAnimation()) {
            if (panelTypeJ4 == PanelType.DETAIL || panelTypeJ4 == PanelType.UNINITIALIZED) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        Integer numValueOf;
        super.onResume();
        AbstractC2184481AUp abstractC2184481AUp = this.f;
        if (abstractC2184481AUp != null) {
            abstractC2184481AUp.LJIILIIL();
        }
        AbstractC2184481AUp abstractC2184481AUp2 = this.f;
        if (abstractC2184481AUp2 != null) {
            abstractC2184481AUp2.LJIILL();
        }
        C2185461AYj c2185461AYj = this.l;
        if (c2185461AYj.LIZIZ == null) {
            c2185461AYj.LIZIZ = (AudioManager) ContextCompat.getSystemService(AppContextManager.INSTANCE.getApplicationContext(), AudioManager.class);
        }
        if (!c2185461AYj.LIZ) {
            if (c2185461AYj.LIZJ == null) {
                c2185461AYj.LIZJ = new C2185471AYk(c2185461AYj);
            }
            AudioManager audioManager = c2185461AYj.LIZIZ;
            if (audioManager != null && (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, c2185461AYj.LIZJ, 3, 2))) != null && numValueOf.intValue() == 1) {
                c2185461AYj.LIZ = true;
            }
        }
    }

    @Override // X.C1AYC
    public final void closePanel() {
        PanelType panelTypeLJIIJJI;
        AbstractC2184481AUp abstractC2184481AUp = this.f;
        if (abstractC2184481AUp != null) {
            panelTypeLJIIJJI = abstractC2184481AUp.LJIIJJI();
        } else {
            panelTypeLJIIJJI = null;
        }
        if (d4(panelTypeLJIIJJI)) {
            try {
                AbstractC2184481AUp abstractC2184481AUp2 = this.f;
                if (abstractC2184481AUp2 != null && abstractC2184481AUp2.b != null) {
                    if (abstractC2184481AUp2.LJIIJJI() == PanelType.SPECIAL_OPEN) {
                        View viewF3 = f3();
                        AbstractC2184481AUp abstractC2184481AUp3 = this.f;
                        Intrinsics.checkNotNull(abstractC2184481AUp3);
                        View viewLJIIJ = abstractC2184481AUp3.LJIIJ();
                        AbstractC2184481AUp abstractC2184481AUp4 = this.f;
                        Intrinsics.checkNotNull(abstractC2184481AUp4);
                        C2184571AUy.LIZ(viewF3, viewLJIIJ, abstractC2184481AUp4.LJIIIZ(), new ALambdaS877S0100000_46(this, 470));
                        return;
                    }
                    View viewF32 = f3();
                    AbstractC2184481AUp abstractC2184481AUp5 = this.f;
                    Intrinsics.checkNotNull(abstractC2184481AUp5);
                    View viewLJIIJ2 = abstractC2184481AUp5.LJIIJ();
                    AbstractC2184481AUp abstractC2184481AUp6 = this.f;
                    Intrinsics.checkNotNull(abstractC2184481AUp6);
                    C2184571AUy.LJIIIIZZ(viewF32, viewLJIIJ2, abstractC2184481AUp6.LJIIIZ(), new ALambdaS877S0100000_46(this, 471));
                    return;
                }
                finish();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.red20", "clopan", "java/lang/Exception", ProfileManager.VERSION);
                finish();
                return;
            }
        }
        finish();
        overridePendingTransition(0, R.anim.__res_0x7f0101b8);
    }

    public static boolean c4(RedPacketInfo redPacketInfo) {
        String str;
        if (redPacketInfo == null) {
            return false;
        }
        C1AYX c1ayx = RedPacketType.Companion;
        Integer numValueOf = Integer.valueOf(redPacketInfo.getRedPacketType());
        c1ayx.getClass();
        if (!C1AYX.LIZ(numValueOf)) {
            return false;
        }
        String[] recvUserIds = redPacketInfo.getRecvUserIds();
        if (recvUserIds != null) {
            str = (String) ArraysKt___ArraysKt.firstOrNull(recvUserIds);
        } else {
            str = null;
        }
        if (C568800MCl.LJIIIIZZ(str)) {
            return false;
        }
        return true;
    }

    public static boolean d4(PanelType panelType) {
        return CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new PanelType[]{PanelType.OPEN, PanelType.SPECIAL_OPEN, PanelType.OVER_DUE, PanelType.FACE_TO_FACE_OPEN, PanelType.FACE_TO_FACE_OVER}), panelType);
    }

    @Override // X.C1AYC
    public final void LLLIIII(RedPacketSendParams openParams) {
        Intrinsics.checkNotNullParameter(openParams, "openParams");
        if (!openParams.isValid()) {
            C0MRZ.LIZIZ("RedPacketReceiveActivity", "openGroupSendPanelByDetail: openParams is not Valid");
            DmtToast.makeNeutralToast(this, R.string.__res_0x7f1147b9).show();
        } else {
            AbstractC2184481AUp abstractC2184481AUp = this.f;
            Intrinsics.checkNotNull(abstractC2184481AUp);
            C2184571AUy.LIZJ(abstractC2184481AUp.LJIIJ(), f3(), new ALambdaS571S0200000_46(this, openParams, 55));
            C0MRZ.LIZJ("RedPacketReceiveActivity", "openGroupSendPanelByDetail");
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewFindViewById = this.d.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.d.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void X3(final Function0<Unit> callback) {
        RedPacketInfoResponse redPacketInfoResponse;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        FavourRpEffectInfo favourRpEmojiInfo;
        String str;
        Message message;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2185381AYb c2185381AYb = n;
        if (c2185381AYb != null && (redPacketInfoResponse = c2185381AYb.LIZJ) != null && (redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse.LJJLIIIJLLLLLLLZ()) != null && (favourRpEmojiInfo = redPacketInfoLJJLIIIJLLLLLLLZ.getFavourRpEmojiInfo()) != null) {
            if (favourRpEmojiInfo.isValid()) {
                String emojiSourceName = favourRpEmojiInfo.getEmojiSourceName();
                C2185381AYb c2185381AYb2 = this.e;
                String secSender = null;
                if (c2185381AYb2 != null) {
                    str = c2185381AYb2.LIZ;
                } else {
                    str = null;
                }
                C1298230jmM c1298230jmM = new C1298230jmM(emojiSourceName, str, "open", new InterfaceC1297890jlo() { // from class: X.1AYi
                    @Override // X.InterfaceC1297890jlo
                    public final void LJ() {
                        this.LIZ._$_findCachedViewById(R.id.e1g).setVisibility(8);
                        this.LIZ._$_findCachedViewById(R.id._0zy_res_0x7f0aaf8e).setVisibility(8);
                    }

                    @Override // X.InterfaceC1297890jlo
                    public final void LIZ(boolean z) {
                        this.LIZ._$_findCachedViewById(R.id.e1g).setVisibility(0);
                        this.LIZ._$_findCachedViewById(R.id._0zy_res_0x7f0aaf8e).setVisibility(0);
                        callback.invoke();
                    }
                });
                if (c2185381AYb2 != null && (message = c2185381AYb2.LIZLLL) != null) {
                    secSender = message.getSecSender();
                }
                c1298230jmM.LJ = C568800MCl.LJIIIIZZ(secSender) ? 1 : 0;
                C1298250jmO.LIZIZ(c1298230jmM);
                return;
            }
            callback.invoke();
            return;
        }
        callback.invoke();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        AbstractC2184481AUp abstractC2184481AUp;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            ev.getX();
            this.k = ev.getY();
            AbstractC2184481AUp abstractC2184481AUp2 = this.f;
            if (abstractC2184481AUp2 != null) {
                abstractC2184481AUp2.LJIIZILJ();
            }
        } else if (action == 1) {
            float y = ev.getY();
            float f = this.k;
            if (y - f > 25.0f) {
                AbstractC2184481AUp abstractC2184481AUp3 = this.f;
                if (abstractC2184481AUp3 != null) {
                    abstractC2184481AUp3.LJIJI();
                }
            } else if (f - ev.getY() > 25.0f && (abstractC2184481AUp = this.f) != null) {
                abstractC2184481AUp.LJIJ();
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    public PanelType j4(C2185381AYb c2185381AYb) {
        boolean z;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        if (c2185381AYb == null) {
            C0MRZ.LIZIZ("RedPacketReceiveActivity", "parsePanelType params null");
            return PanelType.UNINITIALIZED;
        }
        RedPacketInfoResponse redPacketInfoResponse = c2185381AYb.LIZJ;
        if (redPacketInfoResponse != null && redPacketInfoResponse.isValid()) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf = null;
        if (z && redPacketInfoResponse != null) {
            redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse.LJJLIIIJLLLLLLLZ();
        } else {
            redPacketInfoLJJLIIIJLLLLLLLZ = null;
        }
        C1AYX c1ayx = RedPacketType.Companion;
        if (redPacketInfoLJJLIIIJLLLLLLLZ != null) {
            numValueOf = Integer.valueOf(redPacketInfoLJJLIIIJLLLLLLLZ.getRedPacketType());
        }
        c1ayx.getClass();
        if (C1AYX.LIZIZ(numValueOf)) {
            Intrinsics.checkNotNull(redPacketInfoLJJLIIIJLLLLLLLZ);
            if (redPacketInfoLJJLIIIJLLLLLLLZ.isOverDueOrReceived()) {
                return PanelType.FACE_TO_FACE_OVER;
            }
            return PanelType.FACE_TO_FACE_OPEN;
        }
        if (redPacketInfoLJJLIIIJLLLLLLLZ != null) {
            if (redPacketInfoLJJLIIIJLLLLLLLZ.getRecvCardAction() == 2) {
                return PanelType.OPEN;
            }
            if (redPacketInfoLJJLIIIJLLLLLLLZ.isOverDueOrReceived()) {
                return PanelType.OVER_DUE;
            }
        }
        if (c4(redPacketInfoLJJLIIIJLLLLLLLZ)) {
            return PanelType.OPEN;
        }
        if (redPacketInfoLJJLIIIJLLLLLLLZ == null) {
            RedPacketDetailResponse redPacketDetailResponse = c2185381AYb.LJ;
            if (redPacketDetailResponse != null && redPacketDetailResponse.isValid()) {
                return PanelType.DETAIL;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parsePanelType params invalid: ");
            sb.append(c2185381AYb);
            C0MRZ.LIZIZ("RedPacketReceiveActivity", StringBuilderCache.release(sb));
            return PanelType.UNINITIALIZED;
        }
        if (redPacketInfoLJJLIIIJLLLLLLLZ.isNormalType()) {
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            String coverId = redPacketInfoLJJLIIIJLLLLLLLZ.getCoverId();
            redPacketUtils.getClass();
            if (RedPacketUtils.LJIILIIL(coverId)) {
                return PanelType.SPECIAL_OPEN;
            }
        }
        return PanelType.OPEN;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        PanelType panelType;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (IMProxy.get().getMessageService().LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 3);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        C2185381AYb c2185381AYb = n;
        this.f10272m = j4(c2185381AYb);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("panelType: ");
        sb.append(this.f10272m);
        C0MRZ.LIZJ("RedPacketReceiveActivity", StringBuilderCache.release(sb));
        if (d4(this.f10272m)) {
            overridePendingTransition(0, 0);
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d014f);
        if (c2185381AYb != null && (panelType = this.f10272m) != PanelType.UNINITIALIZED) {
            this.e = c2185381AYb;
            h4(panelType);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onCreate: params invalid: ");
        sb2.append(c2185381AYb);
        C0MRZ.LIZIZ("RedPacketReceiveActivity", StringBuilderCache.release(sb2));
        finish();
    }

    public void h4(PanelType panelType) {
        AbstractC2184481AUp springFaceToFaceOverPanel;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ2;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ3;
        RedPacketInfoResponse redPacketInfoResponse;
        RedPacketInfoResponse redPacketInfoResponse2;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        AbstractC2184481AUp abstractC2184481AUp = this.f;
        if (abstractC2184481AUp != null) {
            abstractC2184481AUp.LJIIIIZZ();
        }
        if (this.e == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("panelType invalid: ");
            sb.append(this.e);
            C0MRZ.LIZIZ("RedPacketReceiveActivity", StringBuilderCache.release(sb));
            finish();
            return;
        }
        String str = null;
        switch (C1AYY.LIZ[panelType.ordinal()]) {
            case 1:
                C2185381AYb c2185381AYb = this.e;
                Intrinsics.checkNotNull(c2185381AYb);
                RedPacketInfoResponse redPacketInfoResponse3 = c2185381AYb.LIZJ;
                if (redPacketInfoResponse3 != null) {
                    redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse3.LJJLIIIJLLLLLLLZ();
                } else {
                    redPacketInfoLJJLIIIJLLLLLLLZ = null;
                }
                Intrinsics.checkNotNull(redPacketInfoLJJLIIIJLLLLLLLZ);
                String openMode = redPacketInfoLJJLIIIJLLLLLLLZ.getOpenMode();
                C2185381AYb c2185381AYb2 = this.e;
                if (c2185381AYb2 != null && (redPacketInfoResponse2 = c2185381AYb2.LIZJ) != null) {
                    redPacketInfoLJJLIIIJLLLLLLLZ2 = redPacketInfoResponse2.LJJLIIIJLLLLLLLZ();
                } else {
                    redPacketInfoLJJLIIIJLLLLLLLZ2 = null;
                }
                Intrinsics.checkNotNull(redPacketInfoLJJLIIIJLLLLLLLZ2);
                String openMode2 = redPacketInfoLJJLIIIJLLLLLLLZ2.getOpenMode();
                C2185381AYb c2185381AYb3 = this.e;
                if (c2185381AYb3 != null && (redPacketInfoResponse = c2185381AYb3.LIZJ) != null) {
                    redPacketInfoLJJLIIIJLLLLLLLZ3 = redPacketInfoResponse.LJJLIIIJLLLLLLLZ();
                } else {
                    redPacketInfoLJJLIIIJLLLLLLLZ3 = null;
                }
                boolean zC4 = c4(redPacketInfoLJJLIIIJLLLLLLLZ3);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MsgCanOpen: ");
                sb2.append(false);
                sb2.append(", openMode: ");
                sb2.append(openMode2);
                sb2.append(' ');
                C0MRZ.LIZJ("RedPacketReceiveActivity", StringBuilderCache.release(sb2));
                if (!Intrinsics.areEqual(openMode2, RedPacketOpenMode.NORMAL.getValue()) && !zC4) {
                    if (Intrinsics.areEqual(openMode, RedPacketOpenMode.AUDIO_COMMAND.getValue())) {
                        springFaceToFaceOverPanel = new SpringRedPacketAudioOpenPanel(this, (ViewGroup) _$_findCachedViewById(R.id.e1g), this);
                        break;
                    } else if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{RedPacketOpenMode.WORD_COMMAND.getValue(), RedPacketOpenMode.PHOTO_COMMAND.getValue()}).contains(openMode)) {
                        springFaceToFaceOverPanel = new SpringRedPacketCommandOpenPanel(this, (ViewGroup) _$_findCachedViewById(R.id.e1g), this);
                        break;
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("panelType invalid: ");
                        sb3.append(this.e);
                        C0MRZ.LIZIZ("RedPacketReceiveActivity", StringBuilderCache.release(sb3));
                        finish();
                        springFaceToFaceOverPanel = null;
                        break;
                    }
                } else {
                    springFaceToFaceOverPanel = new RedPacketNormalOpenPanel(this, (ViewGroup) _$_findCachedViewById(R.id.e1g), this);
                    break;
                }
                break;
            case 2:
                springFaceToFaceOverPanel = new SpecialCoverOpenPanel(this, (ViewGroup) _$_findCachedViewById(R.id.e1g), this);
                break;
            case 3:
                springFaceToFaceOverPanel = new RedPacketDetailPanel(this, (ViewGroup) _$_findCachedViewById(R.id.ezg), this);
                break;
            case 4:
                springFaceToFaceOverPanel = new RedPacketOverDuePanel(this, (ViewGroup) _$_findCachedViewById(R.id.e1j), this);
                break;
            case 5:
                final ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.e1g);
                springFaceToFaceOverPanel = new RedPacketNormalOpenPanel(this, viewGroup, this) { // from class: X.1AYM
                    public final RedPacketReceiveActivity.PanelType I;

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel, X.AbstractC2184481AUp
                    public final RedPacketReceiveActivity.PanelType LJIIJJI() {
                        return this.I;
                    }

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketNormalOpenPanel, com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
                    public final void LJJIJIL() throws Resources.NotFoundException {
                        super.LJJIJIL();
                        LJJIIJZLJL().setVisibility(8);
                        LJJI().setVisibility(0);
                        ViewGroup.LayoutParams layoutParams = LJJI().getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                        layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJJI(), layoutParams2);
                        LJIJJLI();
                    }

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketNormalOpenPanel, com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
                    public final void LJJJJJ(String str2) throws Resources.NotFoundException {
                        super.LJJJJJ(str2);
                        LJJIIJ().setVisibility(0);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this, viewGroup, this);
                        Intrinsics.checkNotNullParameter(this, "ctx");
                        Intrinsics.checkNotNullParameter(viewGroup, "container");
                        Intrinsics.checkNotNullParameter(this, "panelHost");
                        this.I = RedPacketReceiveActivity.PanelType.FACE_TO_FACE_OPEN;
                    }
                };
                break;
            case 6:
                springFaceToFaceOverPanel = new SpringFaceToFaceOverPanel(this, (ViewGroup) _$_findCachedViewById(R.id.e1j), this);
                break;
            default:
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("panelType invalid: ");
                sb4.append(this.e);
                C0MRZ.LIZIZ("RedPacketReceiveActivity", StringBuilderCache.release(sb4));
                finish();
                springFaceToFaceOverPanel = null;
                break;
        }
        this.f = springFaceToFaceOverPanel;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("openPanelByOuterParams: ");
        sb5.append(this.f);
        C0MRZ.LIZ("RedPacketReceiveActivity", StringBuilderCache.release(sb5));
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new PanelType[]{PanelType.OPEN, PanelType.SPECIAL_OPEN}).contains(panelType)) {
            X3(new ALambdaS877S0100000_46(this, 475));
        } else {
            AbstractC2184481AUp abstractC2184481AUp2 = this.f;
            if (abstractC2184481AUp2 != null) {
                C2185381AYb c2185381AYb4 = this.e;
                Intrinsics.checkNotNull(c2185381AYb4);
                abstractC2184481AUp2.LJIIL(c2185381AYb4);
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("orderNum : ");
        C2185381AYb c2185381AYb5 = this.e;
        if (c2185381AYb5 != null) {
            str = c2185381AYb5.LIZIZ;
        }
        sb6.append(str);
        C0MRZ.LIZJ("RedPacketReceiveActivity", StringBuilderCache.release(sb6));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return super.onKeyDown(i, event);
    }

    @Override // X.C1AYC
    public final void C2(RedPacketOpenResponse openResponse, C2184441AUl fromPanel) {
        Intrinsics.checkNotNullParameter(openResponse, "openResponse");
        Intrinsics.checkNotNullParameter(fromPanel, "fromPanel");
        RedPacketDetailPanel redPacketDetailPanel = new RedPacketDetailPanel(this, (ViewGroup) _$_findCachedViewById(R.id.ezg), this);
        this.f = redPacketDetailPanel;
        C2184571AUy.LJFF(fromPanel, redPacketDetailPanel.b, new ALambdaS319S0300000_46(this, redPacketDetailPanel, openResponse, 14));
        C0MRZ.LIZJ("RedPacketReceiveActivity", "openDetailPanelByOpen");
    }

    @Override // X.C1AYC
    public void J0(RedPacketOpenResponse openResponse, C2184541AUv fromPanelInfo) {
        Intrinsics.checkNotNullParameter(openResponse, "openResponse");
        Intrinsics.checkNotNullParameter(fromPanelInfo, "fromPanelInfo");
        RedPacketDetailPanel redPacketDetailPanel = new RedPacketDetailPanel(this, (ViewGroup) _$_findCachedViewById(R.id.ezg), this);
        C2185381AYb c2185381AYb = this.e;
        if (c2185381AYb != null) {
            redPacketDetailPanel.LJJIJIL(openResponse, c2185381AYb);
        }
        C2184471AUo c2184471AUo = new C2184471AUo(redPacketDetailPanel, redPacketDetailPanel.b, (View) redPacketDetailPanel.j.getValue());
        this.f = redPacketDetailPanel;
        C2184571AUy.LJ(c2184471AUo, fromPanelInfo);
        C0MRZ.LIZJ("RedPacketReceiveActivity", "openDetailPanelByOpen");
    }

    @Override // X.C1AYC
    public final void a0(RedPacketInfoResponse redPacketInfoResponse, C2184541AUv fromPanelInfo) {
        Intrinsics.checkNotNullParameter(redPacketInfoResponse, "redPacketInfoResponse");
        Intrinsics.checkNotNullParameter(fromPanelInfo, "fromPanelInfo");
        RedPacketDetailPanel redPacketDetailPanel = new RedPacketDetailPanel(this, (ViewGroup) _$_findCachedViewById(R.id.ezg), this);
        C2185381AYb c2185381AYb = this.e;
        if (c2185381AYb != null) {
            RedPacketDetailResponse redPacketDetailResponse = new RedPacketDetailResponse();
            redPacketDetailResponse.LJLJLJ(redPacketInfoResponse.LJJLIIIJLLLLLLLZ());
            redPacketDetailResponse.LJLJLLL(redPacketInfoResponse.LJJLIIJ());
            redPacketDetailPanel.LJJIJL(redPacketDetailResponse, c2185381AYb);
        }
        C2184471AUo c2184471AUo = new C2184471AUo(redPacketDetailPanel, redPacketDetailPanel.b, (View) redPacketDetailPanel.j.getValue());
        this.f = redPacketDetailPanel;
        C2184571AUy.LJ(c2184471AUo, fromPanelInfo);
        C0MRZ.LIZJ("RedPacketReceiveActivity", "openDetailPanelWithoutOpen");
    }

    @Override // X.C1AYC
    public final void p1(RedPacketDetailResponse detailResponse, C2184541AUv fromPanelInfo) {
        Intrinsics.checkNotNullParameter(detailResponse, "detailResponse");
        Intrinsics.checkNotNullParameter(fromPanelInfo, "fromPanelInfo");
        RedPacketDetailPanel redPacketDetailPanel = new RedPacketDetailPanel(this, (ViewGroup) _$_findCachedViewById(R.id.ezg), this);
        C2185381AYb c2185381AYb = this.e;
        if (c2185381AYb != null) {
            c2185381AYb.LJ = detailResponse;
            redPacketDetailPanel.LJIIL(c2185381AYb);
        }
        this.f = redPacketDetailPanel;
        C2184571AUy.LJI(fromPanelInfo, new C2184471AUo(redPacketDetailPanel, redPacketDetailPanel.b, (View) redPacketDetailPanel.j.getValue()), _$_findCachedViewById(R.id._0zy_res_0x7f0aaf8e));
        C0MRZ.LIZJ("RedPacketReceiveActivity", "openDetailPanelByOverDue");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        String str;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResult: ");
        sb.append(i2);
        C0MRZ.LIZJ("RedPacketReceiveActivity", StringBuilderCache.release(sb));
        if (i2 == 7) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            C2185381AYb c2185381AYb = this.e;
            if (c2185381AYb == null || (str = c2185381AYb.LIZ) == null) {
                str = "";
            }
            iChatRoomServiceLIZIZ.LJLLILLLL(str, intent, "", "im_shoot_upload", null, null, null);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // X.C1AYC
    public void p0(RedPacketOpenResponse openResponse, final C2184441AUl simplePanelInfo, C2184541AUv c2184541AUv) {
        Integer numValueOf;
        RedPacketOverDuePanel redPacketOverDuePanel;
        Intrinsics.checkNotNullParameter(openResponse, "openResponse");
        Intrinsics.checkNotNullParameter(simplePanelInfo, "simplePanelInfo");
        C1AYX c1ayx = RedPacketType.Companion;
        RedPacketInfo redPacketInfoLJLIL = openResponse.LJLIL();
        if (redPacketInfoLJLIL != null) {
            numValueOf = Integer.valueOf(redPacketInfoLJLIL.getRedPacketType());
        } else {
            numValueOf = null;
        }
        c1ayx.getClass();
        if (C1AYX.LIZIZ(numValueOf)) {
            redPacketOverDuePanel = new SpringFaceToFaceOverPanel(this, (ViewGroup) _$_findCachedViewById(R.id.e1j), this);
        } else {
            redPacketOverDuePanel = new RedPacketOverDuePanel(this, (ViewGroup) _$_findCachedViewById(R.id.e1j), this);
        }
        C2185381AYb c2185381AYb = this.e;
        if (c2185381AYb != null) {
            RedPacketOverDueViewModel redPacketOverDueViewModelLJJI = redPacketOverDuePanel.LJJI();
            redPacketOverDueViewModelLJJI.getClass();
            redPacketOverDueViewModelLJJI.e = c2185381AYb;
            ((LiveData) redPacketOverDueViewModelLJJI.h.getValue()).setValue(openResponse);
            NextLiveData<RedPacketInfoResponse> nextLiveDataRl1 = redPacketOverDueViewModelLJJI.rl1();
            RedPacketInfoResponse redPacketInfoResponse = new RedPacketInfoResponse();
            redPacketInfoResponse.LJJLJ(openResponse.LJLIL());
            redPacketInfoResponse.LJJLJLI(openResponse.LJLILLLLZI());
            nextLiveDataRl1.setValue(redPacketInfoResponse);
            redPacketOverDueViewModelLJJI.ol1(openResponse.LJLIL());
            redPacketOverDuePanel.LJJIFFI();
            redPacketOverDuePanel.LJJIII();
        }
        final C2184441AUl c2184441AUl = new C2184441AUl(redPacketOverDuePanel, redPacketOverDuePanel.LJIIJ());
        this.f = redPacketOverDuePanel;
        Intrinsics.checkNotNull(c2184441AUl);
        c2184441AUl.LIZIZ.setVisibility(4);
        c2184441AUl.LIZIZ.setScaleX(0.2f);
        c2184441AUl.LIZIZ.setScaleY(0.2f);
        simplePanelInfo.LIZIZ.animate().scaleX(0.2f).scaleY(0.2f).setDuration(150L).withEndAction(new Runnable() { // from class: X.1AUk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                simplePanelInfo.LIZ.LJIIIIZZ();
                c2184441AUl.LIZIZ.setVisibility(0);
                c2184441AUl.LIZIZ.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            }
        }).start();
        C0MRZ.LIZJ("RedPacketReceiveActivity", "openOverDuePanelByOpen");
    }
}
