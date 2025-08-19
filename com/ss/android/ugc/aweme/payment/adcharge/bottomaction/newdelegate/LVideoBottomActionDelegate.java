package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import X.C1684710tpi;
import X.C1689880ty3;
import X.C1691300u0L;
import X.C1691310u0M;
import X.C1691750u14;
import X.C1694220u53;
import X.C1695540u7B;
import X.C545980LMr;
import X.C960790b06;
import X.C960800b07;
import X.InterfaceC1685090tqK;
import X.InterfaceC1691270u0I;
import X.InterfaceC790590Ut4;
import X.RunnableC1691290u0K;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability.IaaBottomActionAbilityV2;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.LVideoBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.experiment.LongVideoAdUISetting;
import com.ss.android.ugc.aweme.payment.experiment.LongVideoPlusAdsBtnStyleExp;
import com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonName;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class LVideoBottomActionDelegate extends BaseBottomActionDelegate implements InterfaceC1691270u0I {
    public static final /* synthetic */ int LJJIJIIJIL = 0;
    public final long LJIIIIZZ;
    public final long LJIIIZ;
    public int LJIIJ;
    public FragmentManager LJIIJJI;
    public C1691750u14 LJIIL;
    public boolean LJIILIIL;
    public LVideoAutoUnlockStatus LJIILJJIL;
    public boolean LJIILL;
    public final int LJIILLIIL;
    public long LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public final C1691300u0L LJIL;
    public final C1691310u0M LJJ;
    public final Lazy LJJI;
    public final RunnableC1691290u0K LJJIFFI;
    public boolean LJJII;
    public boolean LJJIII;
    public final LVideoBottomActionDelegate$readyAutoJumpRunnable$1 LJJIIJ;
    public boolean LJJIIJZLJL;
    public boolean LJJIIZ;
    public long LJJIIZI;
    public boolean LJJIJ;
    public CeButtonName LJJIJIIJI;

    @Override // X.InterfaceC1691260u0H
    public final void LIZLLL() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LVideoAutoUnlockStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LVideoAutoUnlockStatus[] $VALUES;
        public static final LVideoAutoUnlockStatus AWARDING_SELECTION_UNLOCK_AGAIN_DOUBLE_EMPHASIZE;
        public static final LVideoAutoUnlockStatus AWARDING_SELECTION_UNLOCK_AGAIN_DOUBLE_NORMAL;
        public static final LVideoAutoUnlockStatus AWARDING_UNLOCK_AGAIN_SINGLE_EMPHASIZE;
        public static final LVideoAutoUnlockStatus AWARDING_UNLOCK_AGAIN_SINGLE_NORMAL;
        public static final LVideoAutoUnlockStatus MANUAL_CANCEL;
        public static final LVideoAutoUnlockStatus NONE;
        public static final LVideoAutoUnlockStatus PAID_DONE;
        public static final LVideoAutoUnlockStatus PAID_SELECTION_SINGLE_NORMAL;
        public static final LVideoAutoUnlockStatus PREVIEW_SELECTION_SINGLE_NORMAL;
        public static final LVideoAutoUnlockStatus PREVIEW_SELECTION_UNLOCK_DOUBLE_EMPHASIZE;
        public static final LVideoAutoUnlockStatus PREVIEW_SELECTION_UNLOCK_DOUBLE_NORMAL;
        public static final LVideoAutoUnlockStatus PREVIEW_UNLOCK_SINGLE_EMPHASIZE;
        public static final LVideoAutoUnlockStatus PREVIEW_UNLOCK_SINGLE_NORMAL;
        public static final LVideoAutoUnlockStatus READY_CANCEL_AUTO_UNLOCK_DOUBLE_EMPHASIZE;
        public static final LVideoAutoUnlockStatus WAIT_FOR_CURRENT_ADS_SINGLE_EMPHASIZE;

        public static EnumEntries<LVideoAutoUnlockStatus> getEntries() {
            return $ENTRIES;
        }

        public static LVideoAutoUnlockStatus[] values() {
            return (LVideoAutoUnlockStatus[]) $VALUES.clone();
        }

        static {
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus = new LVideoAutoUnlockStatus("NONE", 0);
            NONE = lVideoAutoUnlockStatus;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus2 = new LVideoAutoUnlockStatus("PREVIEW_UNLOCK_SINGLE_NORMAL", 1);
            PREVIEW_UNLOCK_SINGLE_NORMAL = lVideoAutoUnlockStatus2;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus3 = new LVideoAutoUnlockStatus("PREVIEW_SELECTION_UNLOCK_DOUBLE_NORMAL", 2);
            PREVIEW_SELECTION_UNLOCK_DOUBLE_NORMAL = lVideoAutoUnlockStatus3;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus4 = new LVideoAutoUnlockStatus("PREVIEW_UNLOCK_SINGLE_EMPHASIZE", 3);
            PREVIEW_UNLOCK_SINGLE_EMPHASIZE = lVideoAutoUnlockStatus4;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus5 = new LVideoAutoUnlockStatus("PREVIEW_SELECTION_UNLOCK_DOUBLE_EMPHASIZE", 4);
            PREVIEW_SELECTION_UNLOCK_DOUBLE_EMPHASIZE = lVideoAutoUnlockStatus5;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus6 = new LVideoAutoUnlockStatus("PREVIEW_SELECTION_SINGLE_NORMAL", 5);
            PREVIEW_SELECTION_SINGLE_NORMAL = lVideoAutoUnlockStatus6;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus7 = new LVideoAutoUnlockStatus("READY_CANCEL_AUTO_UNLOCK_DOUBLE_EMPHASIZE", 6);
            READY_CANCEL_AUTO_UNLOCK_DOUBLE_EMPHASIZE = lVideoAutoUnlockStatus7;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus8 = new LVideoAutoUnlockStatus("AWARDING_SELECTION_UNLOCK_AGAIN_DOUBLE_NORMAL", 7);
            AWARDING_SELECTION_UNLOCK_AGAIN_DOUBLE_NORMAL = lVideoAutoUnlockStatus8;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus9 = new LVideoAutoUnlockStatus("AWARDING_SELECTION_UNLOCK_AGAIN_DOUBLE_EMPHASIZE", 8);
            AWARDING_SELECTION_UNLOCK_AGAIN_DOUBLE_EMPHASIZE = lVideoAutoUnlockStatus9;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus10 = new LVideoAutoUnlockStatus("AWARDING_UNLOCK_AGAIN_SINGLE_NORMAL", 9);
            AWARDING_UNLOCK_AGAIN_SINGLE_NORMAL = lVideoAutoUnlockStatus10;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus11 = new LVideoAutoUnlockStatus("AWARDING_UNLOCK_AGAIN_SINGLE_EMPHASIZE", 10);
            AWARDING_UNLOCK_AGAIN_SINGLE_EMPHASIZE = lVideoAutoUnlockStatus11;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus12 = new LVideoAutoUnlockStatus("PAID_SELECTION_SINGLE_NORMAL", 11);
            PAID_SELECTION_SINGLE_NORMAL = lVideoAutoUnlockStatus12;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus13 = new LVideoAutoUnlockStatus("PAID_DONE", 12);
            PAID_DONE = lVideoAutoUnlockStatus13;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus14 = new LVideoAutoUnlockStatus("WAIT_FOR_CURRENT_ADS_SINGLE_EMPHASIZE", 13);
            WAIT_FOR_CURRENT_ADS_SINGLE_EMPHASIZE = lVideoAutoUnlockStatus14;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus15 = new LVideoAutoUnlockStatus("MANUAL_CANCEL", 14);
            MANUAL_CANCEL = lVideoAutoUnlockStatus15;
            LVideoAutoUnlockStatus[] lVideoAutoUnlockStatusArr = {lVideoAutoUnlockStatus, lVideoAutoUnlockStatus2, lVideoAutoUnlockStatus3, lVideoAutoUnlockStatus4, lVideoAutoUnlockStatus5, lVideoAutoUnlockStatus6, lVideoAutoUnlockStatus7, lVideoAutoUnlockStatus8, lVideoAutoUnlockStatus9, lVideoAutoUnlockStatus10, lVideoAutoUnlockStatus11, lVideoAutoUnlockStatus12, lVideoAutoUnlockStatus13, lVideoAutoUnlockStatus14, lVideoAutoUnlockStatus15};
            $VALUES = lVideoAutoUnlockStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lVideoAutoUnlockStatusArr);
        }

        public static LVideoAutoUnlockStatus valueOf(String str) {
            return (LVideoAutoUnlockStatus) Enum.valueOf(LVideoAutoUnlockStatus.class, str);
        }

        public LVideoAutoUnlockStatus(String str, int i) {
        }
    }

    @Override // X.InterfaceC1691260u0H
    public final void LIZIZ() {
        if (this.LJIILJJIL == LVideoAutoUnlockStatus.WAIT_FOR_CURRENT_ADS_SINGLE_EMPHASIZE) {
            LJJIJIIJI();
        }
    }

    public final IaaBottomActionAbilityV2 LJIIL() {
        return (IaaBottomActionAbilityV2) this.LJJI.getValue();
    }

    public final boolean LJIL() {
        int i = this.LJIILLIIL;
        if (i != 3 && i != 5) {
            return false;
        }
        return true;
    }

    public final boolean LJJ() {
        int i = this.LJIILLIIL;
        if (i != 4 && i != 5) {
            return false;
        }
        return true;
    }

    public final String LJIIIZ() {
        CeButtonStatus ceButtonStatus;
        if (SetsKt__SetsKt.setOf((Object[]) new LVideoAutoUnlockStatus[]{LVideoAutoUnlockStatus.PREVIEW_SELECTION_UNLOCK_DOUBLE_NORMAL, LVideoAutoUnlockStatus.PREVIEW_UNLOCK_SINGLE_NORMAL, LVideoAutoUnlockStatus.AWARDING_SELECTION_UNLOCK_AGAIN_DOUBLE_NORMAL, LVideoAutoUnlockStatus.AWARDING_UNLOCK_AGAIN_SINGLE_NORMAL}).contains(this.LJIILJJIL)) {
            ceButtonStatus = CeButtonStatus.TRANSPARENT;
        } else {
            ceButtonStatus = CeButtonStatus.EMPHASIZE;
        }
        return ceButtonStatus.getValue();
    }

    public final String LJIJJLI() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdsLVideo aid:");
        Aweme aweme = this.LIZLLL;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" expGroup:");
        sb.append(this.LJIILLIIL);
        return StringBuilderCache.release(sb);
    }

    public final void LJJIIJ() {
        MutableLiveData<String> mutableLiveData;
        String aid;
        Aweme aweme = this.LIZLLL;
        if (aweme != null) {
            QContext qContext = this.LJFF;
            if (qContext != null) {
                ILongVideoPlusService.LIZ.getClass();
                ILongVideoPlusService.Companion.LIZ().LJJJIL(aweme, MapsKt__MapsKt.emptyMap(), qContext, this.LJ, Boolean.valueOf(this.LJJIIJZLJL));
            }
            LJJI(CeButtonName.CHOOSE);
        }
        C1691750u14 c1691750u14 = this.LJIIL;
        if (c1691750u14 != null && (mutableLiveData = c1691750u14.e) != null) {
            Aweme aweme2 = this.LIZLLL;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            mutableLiveData.postValue(aid);
        }
    }

    public final boolean LJJIJLIJ() {
        LVideoAutoUnlockStatus lVideoAutoUnlockStatus = this.LJIILJJIL;
        if (lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.NONE && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.PREVIEW_UNLOCK_SINGLE_NORMAL && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.PREVIEW_SELECTION_UNLOCK_DOUBLE_NORMAL && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.PREVIEW_UNLOCK_SINGLE_EMPHASIZE && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.PREVIEW_SELECTION_UNLOCK_DOUBLE_EMPHASIZE && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.PREVIEW_SELECTION_SINGLE_NORMAL && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.READY_CANCEL_AUTO_UNLOCK_DOUBLE_EMPHASIZE && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.AWARDING_UNLOCK_AGAIN_SINGLE_NORMAL && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.AWARDING_UNLOCK_AGAIN_SINGLE_EMPHASIZE && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.AWARDING_SELECTION_UNLOCK_AGAIN_DOUBLE_NORMAL && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.AWARDING_SELECTION_UNLOCK_AGAIN_DOUBLE_EMPHASIZE && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.WAIT_FOR_CURRENT_ADS_SINGLE_EMPHASIZE && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.MANUAL_CANCEL) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LIZ() {
        Lifecycle lifecycle;
        super.LIZ();
        LJIIL().LJIILLIIL();
        LJJIIJZLJL("onPageUnselect");
        this.LJIILIIL = false;
        LJJIIJZLJL("resetData");
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycle = lifecycleOwnerLJ.getLifecycle()) != null) {
            lifecycle.removeObserver(this.LJIL);
        }
        FragmentManager fragmentManager = this.LJIIJJI;
        if (fragmentManager != null) {
            fragmentManager.removeFragmentOnAttachListener(this.LJJ);
        }
        this.LJIIL = null;
        this.LJIIJJI = null;
        this.LJIJJ = 0;
        this.LJIJJLI = 0;
        this.LJIILJJIL = LVideoAutoUnlockStatus.NONE;
        this.LJIIJ = 1;
        EventBusWrapper.unregister(this);
        this.LJJIJIIJI = null;
        this.LJJIII = false;
    }

    public final void LJJIIZI() {
        LifecycleCoroutineScope lifecycleScope;
        if (!LJJIJLIJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMoveToAutoUnlockNext() -> invalid status: ");
            sb.append(this.LJIILJJIL);
            LJJIIJZLJL(StringBuilderCache.release(sb));
            return;
        }
        if (this.LJIILL) {
            this.LJIILJJIL = LVideoAutoUnlockStatus.PAID_SELECTION_SINGLE_NORMAL;
        } else {
            this.LJIILJJIL = LVideoAutoUnlockStatus.PAID_DONE;
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new LVideoBottomActionDelegate$tryMoveToAllPaid$1(this, null), 3, null);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus] */
    public final void LJJIJ() {
        LifecycleCoroutineScope lifecycleScope;
        if (!LJJIJLIJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMoveToAwardingUnlockNextHighlight() -> invalid status: ");
            sb.append(this.LJIILJJIL);
            LJJIIJZLJL(StringBuilderCache.release(sb));
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = AdsPaymentBottomButtonStatus.DOUBLE_EMPHASIZE;
        if (this.LJIILL && !LJJ()) {
            this.LJIILJJIL = LVideoAutoUnlockStatus.AWARDING_SELECTION_UNLOCK_AGAIN_DOUBLE_EMPHASIZE;
        } else {
            objectRef.element = AdsPaymentBottomButtonStatus.SINGLE_EMPHASIZE;
            this.LJIILJJIL = LVideoAutoUnlockStatus.AWARDING_UNLOCK_AGAIN_SINGLE_EMPHASIZE;
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new LVideoBottomActionDelegate$tryMoveToAwardingUnlockNextHighlight$1(this, objectRef, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIJIIJI() {
        LVideoAutoUnlockStatus lVideoAutoUnlockStatus;
        T t2;
        LifecycleCoroutineScope lifecycleScope;
        if (!LJJIJLIJ() || ((lVideoAutoUnlockStatus = this.LJIILJJIL) != LVideoAutoUnlockStatus.READY_CANCEL_AUTO_UNLOCK_DOUBLE_EMPHASIZE && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.WAIT_FOR_CURRENT_ADS_SINGLE_EMPHASIZE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMoveToManualUnlock() -> invalid status: ");
            sb.append(this.LJIILJJIL);
            LJJIIJZLJL(StringBuilderCache.release(sb));
            return;
        }
        if (LJIL()) {
            QmiHandler.removeCallbacks2(this.LJI, this.LJJIIJ);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (this.LJIILL && !LJJ()) {
            t2 = AdsPaymentBottomButtonStatus.DOUBLE_EMPHASIZE;
        } else {
            t2 = AdsPaymentBottomButtonStatus.SINGLE_EMPHASIZE;
        }
        objectRef.element = t2;
        this.LJIILJJIL = LVideoAutoUnlockStatus.MANUAL_CANCEL;
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new LVideoBottomActionDelegate$tryMoveToManualCancel$1(this, objectRef, null), 3, null);
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [T, com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus] */
    public final boolean LJJIJIIJIL() {
        LifecycleCoroutineScope lifecycleScope;
        if (!LJJIJLIJ() || this.LJIILJJIL == LVideoAutoUnlockStatus.READY_CANCEL_AUTO_UNLOCK_DOUBLE_EMPHASIZE || (!LJJ() && this.LJIILJJIL == LVideoAutoUnlockStatus.MANUAL_CANCEL)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMoveToPrepareAutoUnlockCurrent() -> invalid status: ");
            sb.append(this.LJIILJJIL);
            LJJIIJZLJL(StringBuilderCache.release(sb));
            return false;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = AdsPaymentBottomButtonStatus.DOUBLE_NORMAL;
        if (this.LJIILL) {
            if (LJJ()) {
                this.LJIILJJIL = LVideoAutoUnlockStatus.PREVIEW_SELECTION_SINGLE_NORMAL;
                objectRef.element = AdsPaymentBottomButtonStatus.SINGLE_NORMAL;
            } else {
                this.LJIILJJIL = LVideoAutoUnlockStatus.PREVIEW_SELECTION_UNLOCK_DOUBLE_NORMAL;
            }
        } else {
            objectRef.element = AdsPaymentBottomButtonStatus.SINGLE_NORMAL;
            this.LJIILJJIL = LVideoAutoUnlockStatus.PREVIEW_UNLOCK_SINGLE_NORMAL;
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) == null) {
            return true;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new LVideoBottomActionDelegate$tryMoveToPreviewUnlock$1(this, objectRef, null), 3, null);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus] */
    public final void LJJIJIL() {
        LVideoAutoUnlockStatus lVideoAutoUnlockStatus;
        LifecycleCoroutineScope lifecycleScope;
        if (!LJJIJLIJ() || ((lVideoAutoUnlockStatus = this.LJIILJJIL) != LVideoAutoUnlockStatus.PREVIEW_UNLOCK_SINGLE_NORMAL && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.PREVIEW_SELECTION_UNLOCK_DOUBLE_NORMAL && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.PREVIEW_SELECTION_SINGLE_NORMAL && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.NONE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMoveToPrepareAutoUnlockCurrentHighlight() -> invalid status: ");
            sb.append(this.LJIILJJIL);
            LJJIIJZLJL(StringBuilderCache.release(sb));
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = AdsPaymentBottomButtonStatus.DOUBLE_EMPHASIZE;
        if (this.LJIILL) {
            this.LJIILJJIL = LVideoAutoUnlockStatus.PREVIEW_SELECTION_UNLOCK_DOUBLE_EMPHASIZE;
            if (LJJ()) {
                this.LJIILJJIL = LVideoAutoUnlockStatus.PREVIEW_UNLOCK_SINGLE_EMPHASIZE;
                objectRef.element = AdsPaymentBottomButtonStatus.SINGLE_EMPHASIZE;
            }
        } else {
            objectRef.element = AdsPaymentBottomButtonStatus.SINGLE_EMPHASIZE;
            this.LJIILJJIL = LVideoAutoUnlockStatus.PREVIEW_UNLOCK_SINGLE_EMPHASIZE;
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new LVideoBottomActionDelegate$tryMoveToPreviewUnlockHighlight$1(this, objectRef, null), 3, null);
    }

    public final void LJJIJL() {
        LifecycleCoroutineScope lifecycleScope;
        if (LJJIJLIJ() && this.LJIILJJIL == LVideoAutoUnlockStatus.READY_CANCEL_AUTO_UNLOCK_DOUBLE_EMPHASIZE) {
            this.LJIILJJIL = LVideoAutoUnlockStatus.WAIT_FOR_CURRENT_ADS_SINGLE_EMPHASIZE;
            LifecycleOwner lifecycleOwnerLJ = LJ();
            if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new LVideoBottomActionDelegate$tryMoveToWaitForCurrentAds$1(this, null), 3, null);
            }
            LJJIII(CePaidEntrance.AUTO_UNLOCK_BUTTON, true, BtnUnitType.RIGHT_OF_DOUBLE);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryMoveToWaitForCurrentAds() -> invalid status: ");
        sb.append(this.LJIILJJIL);
        LJJIIJZLJL(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1691270u0I
    public final void LJFF(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJJIIJZLJL("onHasFullRight tryMoveToAllPaid");
        LJJIIZI();
        this.LJJIIJZLJL = true;
    }

    @Override // X.InterfaceC1691270u0I
    public final void LJI(Long l) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnlockDuration ");
        sb.append(l);
        LJJIIJZLJL(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, X.InterfaceC1691190u0A
    public final void LJIIJJI(C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = 0;
        LJJIIJZLJL("onBlockShow ");
        if (this.LJIILJJIL != LVideoAutoUnlockStatus.READY_CANCEL_AUTO_UNLOCK_DOUBLE_EMPHASIZE) {
            if (params.LIZ == 2) {
                QmiHandler.removeCallbacks2(this.LJI, this.LJJIFFI);
                this.LJI.post(this.LJJIFFI);
            } else {
                LJJIJIL();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILJJIL(FeedPausePlayParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJJIIJZLJL("FeedPlayProgressParam onPause");
        if (this.LJJIIZI >= 1000 && this.LJIILJJIL == LVideoAutoUnlockStatus.READY_CANCEL_AUTO_UNLOCK_DOUBLE_EMPHASIZE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMoveToManualCancel becauseFeedPlayProgressParam onPause remainDuration： ");
            sb.append(this.LJJIIZI);
            LJJIIJZLJL(StringBuilderCache.release(sb));
            LJJIJIIJI();
        }
    }

    public final void LJJIFFI(CeButtonName ceButtonName) {
        if (this.LJJIJIIJI == ceButtonName) {
            return;
        }
        this.LJJIJIIJI = ceButtonName;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ce_button_name", ceButtonName.getValue());
        LJIIL().LJIJJLI("ce_iaacontent_leftbutton_show", linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobLeftButtonShow ");
        sb.append(linkedHashMap);
        LJJIIJZLJL(StringBuilderCache.release(sb));
    }

    public final void LJJIIJZLJL(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        String strLJIJJLI = LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Reflection.getOrCreateKotlinClass(LVideoBottomActionDelegate.class).getSimpleName());
        sb.append(' ');
        sb.append(log);
        ALog.i(strLJIJJLI, StringBuilderCache.release(sb));
    }

    public final void LJJIIZ(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        String strLJIJJLI = LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Reflection.getOrCreateKotlinClass(LVideoBottomActionDelegate.class).getSimpleName());
        sb.append(' ');
        sb.append(log);
        ALog.v(strLJIJJLI, StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0u0L] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0u0M] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0u0K] */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.LVideoBottomActionDelegate$readyAutoJumpRunnable$1] */
    public LVideoBottomActionDelegate(IFeedBottomBtnAbility feedBottomBtnAbility) {
        long jLJ;
        long jLJI;
        super(feedBottomBtnAbility);
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        C1695540u7B c1695540u7BLIZ = LongVideoAdUISetting.LIZ();
        if (c1695540u7BLIZ != null) {
            jLJ = c1695540u7BLIZ.LJ() * 1000;
        } else {
            jLJ = PageSessionHandleDelay.DEFAULT;
        }
        this.LJIIIIZZ = jLJ;
        C1695540u7B c1695540u7BLIZ2 = LongVideoAdUISetting.LIZ();
        if (c1695540u7BLIZ2 != null) {
            jLJI = c1695540u7BLIZ2.LJI() * 1000;
        } else {
            jLJI = 2000;
        }
        this.LJIIIZ = jLJI;
        this.LJIIJ = 1;
        this.LJIILJJIL = LVideoAutoUnlockStatus.NONE;
        this.LJIILLIIL = LongVideoPlusAdsBtnStyleExp.LIZ();
        this.LJIJ = "选集";
        this.LJIJI = "选集";
        this.LJIL = new ByteXGenericLifecycleObserver() { // from class: X.0u0L
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.LJJIIJZLJL("LifecycleObserver onPause");
                LVideoBottomActionDelegate lVideoBottomActionDelegate = this.a;
                lVideoBottomActionDelegate.LJJIIJZLJL("onUserLeavePage");
                LVideoBottomActionDelegate.LVideoAutoUnlockStatus lVideoAutoUnlockStatus = lVideoBottomActionDelegate.LJIILJJIL;
                if (lVideoAutoUnlockStatus == LVideoBottomActionDelegate.LVideoAutoUnlockStatus.READY_CANCEL_AUTO_UNLOCK_DOUBLE_EMPHASIZE || lVideoAutoUnlockStatus == LVideoBottomActionDelegate.LVideoAutoUnlockStatus.WAIT_FOR_CURRENT_ADS_SINGLE_EMPHASIZE) {
                    lVideoBottomActionDelegate.LJJIJIIJI();
                }
            }
        };
        this.LJJ = new InterfaceC790590Ut4() { // from class: X.0u0M
            @Override // X.InterfaceC790590Ut4
            public final void LJI(Fragment fragment, FragmentManager fragmentManager) {
                Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
                Intrinsics.checkNotNullParameter(fragment, "<unused var>");
                LVideoBottomActionDelegate lVideoBottomActionDelegate = this.a;
                lVideoBottomActionDelegate.LJJIIJZLJL("onUserLeavePage");
                LVideoBottomActionDelegate.LVideoAutoUnlockStatus lVideoAutoUnlockStatus = lVideoBottomActionDelegate.LJIILJJIL;
                if (lVideoAutoUnlockStatus == LVideoBottomActionDelegate.LVideoAutoUnlockStatus.READY_CANCEL_AUTO_UNLOCK_DOUBLE_EMPHASIZE || lVideoAutoUnlockStatus == LVideoBottomActionDelegate.LVideoAutoUnlockStatus.WAIT_FOR_CURRENT_ADS_SINGLE_EMPHASIZE) {
                    lVideoBottomActionDelegate.LJJIJIIJI();
                }
            }
        };
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedBottomBtnAbility, 747));
        this.LJJIFFI = new Runnable() { // from class: X.0u0K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LJJ()) {
                    LVideoBottomActionDelegate lVideoBottomActionDelegate = this.a;
                    if (lVideoBottomActionDelegate.LJIILL && !C1692470u2E.LIZ(lVideoBottomActionDelegate.LIZLLL)) {
                        LVideoBottomActionDelegate lVideoBottomActionDelegate2 = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("turnHighLightRunnable return because inSingleButtonExpGroup:");
                        sb.append(this.a.LJJ());
                        sb.append("selectionExist:");
                        sb.append(this.a.LJIILL);
                        sb.append(" hasawarded:");
                        sb.append(C1692470u2E.LIZ(this.a.LIZLLL));
                        sb.append(" expgroup:");
                        sb.append(this.a.LJIILLIIL);
                        lVideoBottomActionDelegate2.LJJIIJZLJL(StringBuilderCache.release(sb));
                        return;
                    }
                }
                if (C1692470u2E.LIZ(this.a.LIZLLL)) {
                    this.a.LJJIJ();
                } else {
                    this.a.LJJIJIL();
                }
                LVideoBottomActionDelegate lVideoBottomActionDelegate3 = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryMoveToPrepareAutoUnlockCurrentHighlight() hasAwarded:");
                sb2.append(C1692470u2E.LIZ(this.a.LIZLLL));
                lVideoBottomActionDelegate3.LJJIIJZLJL(StringBuilderCache.release(sb2));
            }
        };
        this.LJJIIJ = new Runnable() { // from class: com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.LVideoBottomActionDelegate$readyAutoJumpRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleCoroutineScope lifecycleScope;
                LVideoBottomActionDelegate lVideoBottomActionDelegate = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryMoveToReadyUnlockHighlight() READY_CANCEL_AUTO_UNLOCK_DOUBLE_EMPHASIZE: ");
                sb.append(this.a.LJIJJLI);
                lVideoBottomActionDelegate.LJJIIJZLJL(StringBuilderCache.release(sb));
                LVideoBottomActionDelegate lVideoBottomActionDelegate2 = this.a;
                if (lVideoBottomActionDelegate2.LJIJJLI > 0) {
                    LifecycleOwner lifecycleOwnerLJ = lVideoBottomActionDelegate2.LJ();
                    if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new LVideoBottomActionDelegate$readyAutoJumpRunnable$1$run$1(this.a, null), 3, null);
                    }
                    this.a.LJI.postDelayed(this, 1000L);
                    LVideoBottomActionDelegate lVideoBottomActionDelegate3 = this.a;
                    lVideoBottomActionDelegate3.LJIJJLI--;
                    return;
                }
                lVideoBottomActionDelegate2.LJJIJL();
            }
        };
        new ALambdaS909S0100000_25(this, 148);
        this.LJJIIZI = -1L;
    }

    @Override // X.InterfaceC1691270u0I
    public final void LJII(C960790b06 params) {
        long j;
        LVideoAdChargeInfo lVideoAdChargeInfo;
        LVideoAdChargeInfo lVideoAdChargeInfo2;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = this.LIZLLL;
        if (aweme != null && (lVideoAdChargeInfo2 = aweme.lvideoAdChargeConfig) != null && this.LJIIZILJ == lVideoAdChargeInfo2.remainedAdCount) {
            LJJIIZ("onAdAwardTiming return because remainAdCount not update");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAdAwardTiming ");
        sb.append(params.LIZ);
        LJJIIJZLJL(StringBuilderCache.release(sb));
        LJJIJ();
        Aweme aweme2 = this.LIZLLL;
        if (aweme2 != null && (lVideoAdChargeInfo = aweme2.lvideoAdChargeConfig) != null) {
            j = lVideoAdChargeInfo.remainedAdCount;
        } else {
            j = 0;
        }
        this.LJIIZILJ = j;
    }

    public final void LJJI(CeButtonName ceButtonName) {
        String aid;
        Map<String, String> linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("ce_button_name", ceButtonName.getValue());
        LJIIL().LJIJJLI("ce_iaacontent_leftbutton_click", linkedHashMap2);
        Pair[] pairArr = new Pair[1];
        Aweme aweme = this.LIZLLL;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        pairArr[0] = TuplesKt.to("ce_item_id", aid);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        InterfaceC1685090tqK interfaceC1685090tqK = LJIIL().h;
        if (interfaceC1685090tqK == null || (linkedHashMap = interfaceC1685090tqK.getMobParams()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        mapMutableMapOf.putAll(linkedHashMap);
        this.LIZIZ.LIZJ(false, BtnUnitType.LEFT_OF_DOUBLE, mapMutableMapOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobLeftButtonClick ");
        sb.append(linkedHashMap2);
        LJJIIJZLJL(StringBuilderCache.release(sb));
    }

    public final void LJJII(CePaidEntrance cePaidEntrance) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.LJJII) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_double_list", str);
        linkedHashMap.put("ce_button_status", LJIIIZ());
        linkedHashMap.put("ce_paid_entrance", cePaidEntrance.getValue());
        LJIIL().LJIJJLI("ce_iaacontent_button_show", linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobPayButtonShow ");
        sb.append(linkedHashMap);
        LJJIIJZLJL(StringBuilderCache.release(sb));
    }

    @Subscribe
    public final void onSeekBarDragEvent(C545980LMr event) {
        int iLJ;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSeekBarDragEvent ");
        sb.append(event.LIZ);
        LJJIIJZLJL(StringBuilderCache.release(sb));
        int i = this.LJIJJLI;
        C1695540u7B c1695540u7BLIZ = LongVideoAdUISetting.LIZ();
        if (c1695540u7BLIZ != null) {
            iLJ = (int) c1695540u7BLIZ.LJ();
        } else {
            iLJ = 0;
        }
        if (i < iLJ) {
            QmiHandler.removeCallbacks2(this.LJI, this.LJJIIJ);
            LJJIJIIJI();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onSeekBarDragEvent countDown:");
            sb2.append(this.LJIJJLI);
            sb2.append(" so removecallback readyAutoJumpRunnable");
            LJJIIJZLJL(StringBuilderCache.release(sb2));
        }
        this.LJJIJ = true;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, X.InterfaceC1691190u0A
    public final void LJIIJ(C960800b07 params) {
        int iLJ;
        LifecycleCoroutineScope lifecycleScope;
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJJIIZI = params.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPreviewing1 ");
        sb.append(params.LIZ);
        LJJIIZ(StringBuilderCache.release(sb));
        if (this.LJIILJJIL == LVideoAutoUnlockStatus.MANUAL_CANCEL) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPreviewing6 return because already cancel ");
            sb2.append(params.LIZ);
            LJJIIZ(StringBuilderCache.release(sb2));
            return;
        }
        if (LJJ() && this.LJIILL) {
            LJJIJIIJIL();
        }
        if (params.LIZ <= this.LJIIIIZZ) {
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus = this.LJIILJJIL;
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus2 = LVideoAutoUnlockStatus.READY_CANCEL_AUTO_UNLOCK_DOUBLE_EMPHASIZE;
            if (lVideoAutoUnlockStatus == lVideoAutoUnlockStatus2) {
                return;
            }
            if (this.LJJIJ && LJIL()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onPreviewing newSeek and ");
                sb3.append(params.LIZ);
                sb3.append(" so cantAutoJump is true");
                LJJIIJZLJL(StringBuilderCache.release(sb3));
                this.LJJIIZ = true;
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onPreviewing5 ");
            sb4.append(params.LIZ);
            sb4.append(" inAutoJumpExpGroup： ");
            sb4.append(LJIL());
            LJJIIZ(StringBuilderCache.release(sb4));
            if (LJIL() && !this.LJJIIZ) {
                LJJIIJZLJL("onPreviewing tryMoveToReadyUnlockHighlight");
                if (LJJIJLIJ() && LJIL()) {
                    LVideoAutoUnlockStatus lVideoAutoUnlockStatus3 = this.LJIILJJIL;
                    if (lVideoAutoUnlockStatus3 == LVideoAutoUnlockStatus.PREVIEW_UNLOCK_SINGLE_NORMAL || lVideoAutoUnlockStatus3 == LVideoAutoUnlockStatus.PREVIEW_UNLOCK_SINGLE_EMPHASIZE || lVideoAutoUnlockStatus3 == LVideoAutoUnlockStatus.PREVIEW_SELECTION_SINGLE_NORMAL || lVideoAutoUnlockStatus3 == LVideoAutoUnlockStatus.PREVIEW_SELECTION_UNLOCK_DOUBLE_NORMAL || lVideoAutoUnlockStatus3 == LVideoAutoUnlockStatus.PREVIEW_SELECTION_UNLOCK_DOUBLE_EMPHASIZE || lVideoAutoUnlockStatus3 == LVideoAutoUnlockStatus.NONE) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("tryMoveToReadyUnlockHighlight() currentAutoUnlockStatus: ");
                        sb5.append(this.LJIILJJIL);
                        LJJIIJZLJL(StringBuilderCache.release(sb5));
                        int i = this.LJIJJ;
                        if (i < this.LJIIJ && this.LJIILJJIL != lVideoAutoUnlockStatus2) {
                            this.LJIILJJIL = lVideoAutoUnlockStatus2;
                            this.LJIJJ = i + 1;
                            C1695540u7B c1695540u7BLIZ = LongVideoAdUISetting.LIZ();
                            if (c1695540u7BLIZ != null) {
                                iLJ = (int) c1695540u7BLIZ.LJ();
                            } else {
                                iLJ = 0;
                            }
                            this.LJIJJLI = iLJ;
                            LifecycleOwner lifecycleOwnerLJ = LJ();
                            if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new LVideoBottomActionDelegate$tryMoveToReadyUnlockHighlight$1(this, null), 3, null);
                            }
                            this.LJI.postDelayed(this.LJJIIJ, 1000L);
                        }
                    }
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("tryMoveToReadyUnlockHighlight() -> invalid expGroup: ");
                    sb6.append(this.LJIILLIIL);
                    sb6.append(" or invalid status: ");
                    sb6.append(this.LJIILJJIL);
                    LJJIIJZLJL(StringBuilderCache.release(sb6));
                }
            }
        }
        this.LJJIJ = false;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJ(DuxTextView duxTextView) {
        String strLJ;
        C1689880ty3 c1689880ty3LIZ;
        String strLIZLLL;
        LVideoAdChargeInfo lVideoAdChargeInfo;
        C1689880ty3 c1689880ty3LIZ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInitSingleButton currentAutoUnlockStatus： ");
        sb.append(this.LJIILJJIL);
        LJJIIJZLJL(StringBuilderCache.release(sb));
        this.LJJII = false;
        LVideoAutoUnlockStatus lVideoAutoUnlockStatus = this.LJIILJJIL;
        Long lValueOf = null;
        if (lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.PREVIEW_SELECTION_SINGLE_NORMAL && lVideoAutoUnlockStatus != LVideoAutoUnlockStatus.PAID_SELECTION_SINGLE_NORMAL) {
            if ((lVideoAutoUnlockStatus == LVideoAutoUnlockStatus.PREVIEW_UNLOCK_SINGLE_NORMAL || lVideoAutoUnlockStatus == LVideoAutoUnlockStatus.PREVIEW_UNLOCK_SINGLE_EMPHASIZE || lVideoAutoUnlockStatus == LVideoAutoUnlockStatus.MANUAL_CANCEL) && duxTextView != null) {
                duxTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                duxTextView.setGravity(17);
                float f = 10;
                duxTextView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                C1695540u7B c1695540u7BLIZ = LongVideoAdUISetting.LIZ();
                if (c1695540u7BLIZ == null || (c1689880ty3LIZ = c1695540u7BLIZ.LIZ()) == null || (strLJ = c1689880ty3LIZ.LJ()) == null) {
                    strLJ = "免费解锁时长";
                }
                duxTextView.setText(strLJ);
                LJJII(CePaidEntrance.TRY_BUTTON);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS19S0200000_6(duxTextView, this, 118));
            }
            LVideoAutoUnlockStatus lVideoAutoUnlockStatus2 = this.LJIILJJIL;
            if ((lVideoAutoUnlockStatus2 == LVideoAutoUnlockStatus.AWARDING_UNLOCK_AGAIN_SINGLE_NORMAL || lVideoAutoUnlockStatus2 == LVideoAutoUnlockStatus.AWARDING_UNLOCK_AGAIN_SINGLE_EMPHASIZE) && duxTextView != null) {
                duxTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                duxTextView.setGravity(17);
                float f2 = 10;
                duxTextView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                C1695540u7B c1695540u7BLIZ2 = LongVideoAdUISetting.LIZ();
                if (c1695540u7BLIZ2 == null || (c1689880ty3LIZ2 = c1695540u7BLIZ2.LIZ()) == null || (strLIZLLL = c1689880ty3LIZ2.LIZLLL()) == null) {
                    strLIZLLL = "再看%s次解锁全集";
                }
                Object[] objArr = new Object[1];
                Aweme aweme = this.LIZLLL;
                if (aweme != null && (lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) != null) {
                    lValueOf = Long.valueOf(lVideoAdChargeInfo.remainedAdCount);
                }
                objArr[0] = lValueOf;
                String str = String.format(strLIZLLL, Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                duxTextView.setText(str);
                LJJII(CePaidEntrance.AGAIN_BUTTON);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS19S0200000_6(duxTextView, this, 119));
                return;
            }
            return;
        }
        if (duxTextView != null) {
            duxTextView.setText(this.LJIJI);
            Drawable drawable = ContextCompat.getDrawable(duxTextView.getContext(), R.drawable.__res_0x7f082ce2);
            Drawable drawable2 = ContextCompat.getDrawable(duxTextView.getContext(), R.drawable.__res_0x7f082ae3);
            duxTextView.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            duxTextView.setGravity(16);
            float f3 = 10;
            duxTextView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            duxTextView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, drawable2, (Drawable) null);
            LJJIFFI(CeButtonName.CHOOSE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, this, 858));
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJI(final DuxTextView duxTextView, DuxTextView duxTextView2) {
        String strLJ;
        C1689880ty3 c1689880ty3LIZ;
        final int intrinsicWidth;
        Long lValueOf;
        String strLIZLLL;
        LVideoAdChargeInfo lVideoAdChargeInfo;
        C1689880ty3 c1689880ty3LIZ2;
        LVideoAdChargeInfo lVideoAdChargeInfo2;
        final int intrinsicWidth2;
        String strLIZJ;
        C1689880ty3 c1689880ty3LIZ3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInitDoubleButton currentAutoUnlockStatus： ");
        sb.append(this.LJIILJJIL);
        LJJIIJZLJL(StringBuilderCache.release(sb));
        this.LJJII = true;
        LVideoAutoUnlockStatus lVideoAutoUnlockStatus = this.LJIILJJIL;
        Long lValueOf2 = null;
        if (lVideoAutoUnlockStatus == LVideoAutoUnlockStatus.PREVIEW_SELECTION_UNLOCK_DOUBLE_NORMAL || lVideoAutoUnlockStatus == LVideoAutoUnlockStatus.PREVIEW_SELECTION_UNLOCK_DOUBLE_EMPHASIZE || lVideoAutoUnlockStatus == LVideoAutoUnlockStatus.NONE || lVideoAutoUnlockStatus == LVideoAutoUnlockStatus.MANUAL_CANCEL) {
            if (duxTextView != null) {
                duxTextView.setGravity(8388627);
                Drawable drawable = ContextCompat.getDrawable(duxTextView.getContext(), R.drawable.__res_0x7f082ce2);
                duxTextView.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                if (drawable != null) {
                    drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                }
                duxTextView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
                if (drawable != null) {
                    intrinsicWidth = drawable.getIntrinsicWidth();
                } else {
                    intrinsicWidth = 0;
                }
                duxTextView.setText(this.LJIJ);
                TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.0cxR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context;
                        QContext qContext = this.a.LJFF;
                        if (qContext != null) {
                            context = qContext.context();
                        } else {
                            context = null;
                        }
                        duxTextView.setPadding(((int) ((((ScreenUtils.getScreenWidth(context) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 113, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 2) - (intrinsicWidth + duxTextView.getTextSize())) / 2)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                    }
                });
                if (!this.LJJIII) {
                    LJJIFFI(CeButtonName.CHOOSE);
                    this.LJJIII = true;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, this, 857));
            }
            if (duxTextView2 != null) {
                C1695540u7B c1695540u7BLIZ = LongVideoAdUISetting.LIZ();
                if (c1695540u7BLIZ == null || (c1689880ty3LIZ = c1695540u7BLIZ.LIZ()) == null || (strLJ = c1689880ty3LIZ.LJ()) == null) {
                    strLJ = "免费解锁时长";
                }
                duxTextView2.setText(strLJ);
                LJJII(CePaidEntrance.TRY_BUTTON);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS19S0200000_6(duxTextView2, this, 117));
            }
        }
        if (this.LJIILJJIL == LVideoAutoUnlockStatus.READY_CANCEL_AUTO_UNLOCK_DOUBLE_EMPHASIZE) {
            if (duxTextView != null) {
                duxTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                duxTextView.setGravity(17);
                duxTextView.setPadding(0, 0, 0, 0);
                duxTextView.setText("取消");
                LJJIFFI(CeButtonName.CANCEL);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, this, 855));
            }
            if (duxTextView2 != null) {
                C1695540u7B c1695540u7BLIZ2 = LongVideoAdUISetting.LIZ();
                if (c1695540u7BLIZ2 == null || (c1689880ty3LIZ3 = c1695540u7BLIZ2.LIZ()) == null || (strLIZJ = c1689880ty3LIZ3.LIZJ()) == null) {
                    strLIZJ = "即将进入广告%ss";
                }
                String str = String.format(strLIZJ, Arrays.copyOf(new Object[]{Integer.valueOf(this.LJIJJLI)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                duxTextView2.setText(str);
                LJJII(CePaidEntrance.AUTO_UNLOCK_BUTTON);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS19S0200000_6(duxTextView2, this, 115));
            }
        }
        LVideoAutoUnlockStatus lVideoAutoUnlockStatus2 = this.LJIILJJIL;
        if (lVideoAutoUnlockStatus2 == LVideoAutoUnlockStatus.AWARDING_SELECTION_UNLOCK_AGAIN_DOUBLE_NORMAL || lVideoAutoUnlockStatus2 == LVideoAutoUnlockStatus.AWARDING_SELECTION_UNLOCK_AGAIN_DOUBLE_EMPHASIZE) {
            if (duxTextView != null) {
                duxTextView.setGravity(8388627);
                Drawable drawable2 = ContextCompat.getDrawable(duxTextView.getContext(), R.drawable.__res_0x7f082ce2);
                duxTextView.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                if (drawable2 != null) {
                    drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                }
                duxTextView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
                if (drawable2 != null) {
                    intrinsicWidth2 = drawable2.getIntrinsicWidth();
                } else {
                    intrinsicWidth2 = 0;
                }
                duxTextView.setText(this.LJIJ);
                TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.0cxS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context;
                        QContext qContext = this.a.LJFF;
                        if (qContext != null) {
                            context = qContext.context();
                        } else {
                            context = null;
                        }
                        duxTextView.setPadding(((int) ((((ScreenUtils.getScreenWidth(context) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 113, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 2) - (intrinsicWidth2 + duxTextView.getTextSize())) / 2)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                    }
                });
                LJJIFFI(CeButtonName.CHOOSE);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, this, 856));
            }
            if (duxTextView2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("update unlock button text, remainedAdCount=");
                Aweme aweme = this.LIZLLL;
                if (aweme != null && (lVideoAdChargeInfo2 = aweme.lvideoAdChargeConfig) != null) {
                    lValueOf = Long.valueOf(lVideoAdChargeInfo2.remainedAdCount);
                } else {
                    lValueOf = null;
                }
                sb2.append(lValueOf);
                LJJIIJZLJL(StringBuilderCache.release(sb2));
                C1695540u7B c1695540u7BLIZ3 = LongVideoAdUISetting.LIZ();
                if (c1695540u7BLIZ3 == null || (c1689880ty3LIZ2 = c1695540u7BLIZ3.LIZ()) == null || (strLIZLLL = c1689880ty3LIZ2.LIZLLL()) == null) {
                    strLIZLLL = "再看%s次解锁全集";
                }
                Object[] objArr = new Object[1];
                Aweme aweme2 = this.LIZLLL;
                if (aweme2 != null && (lVideoAdChargeInfo = aweme2.lvideoAdChargeConfig) != null) {
                    lValueOf2 = Long.valueOf(lVideoAdChargeInfo.remainedAdCount);
                }
                objArr[0] = lValueOf2;
                String str2 = String.format(strLIZLLL, Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                duxTextView2.setText(str2);
                LJJII(CePaidEntrance.AGAIN_BUTTON);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS19S0200000_6(duxTextView2, this, 116));
            }
        }
    }

    public final void LJJIII(CePaidEntrance cePaidEntrance, boolean z, BtnUnitType btnUnitType) {
        String str;
        String str2;
        String aid;
        Map<String, String> linkedHashMap;
        if (this.LJIILIIL) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (this.LJJII) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap2.put("is_double_list", str);
            if (z) {
                str2 = "auto";
            } else {
                str2 = "click";
            }
            linkedHashMap2.put("click_type", str2);
            linkedHashMap2.put("ce_button_status", LJIIIZ());
            linkedHashMap2.put("ce_paid_entrance", cePaidEntrance.getValue());
            IaaBottomActionAbilityV2 iaaBottomActionAbilityV2LJIIL = LJIIL();
            iaaBottomActionAbilityV2LJIIL.getClass();
            iaaBottomActionAbilityV2LJIIL.LIZLLL(linkedHashMap2);
            LJIIL().LJIJJLI("ce_iaacontent_button_click", linkedHashMap2);
            Pair[] pairArr = new Pair[1];
            Aweme aweme = this.LIZLLL;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            pairArr[0] = TuplesKt.to("ce_item_id", aid);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            InterfaceC1685090tqK interfaceC1685090tqK = LJIIL().h;
            if (interfaceC1685090tqK == null || (linkedHashMap = interfaceC1685090tqK.getMobParams()) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            mapMutableMapOf.putAll(linkedHashMap);
            this.LIZIZ.LIZJ(false, btnUnitType, mapMutableMapOf);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobPayButtonClick ");
            sb.append(linkedHashMap2);
            LJJIIJZLJL(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("openAd fail because isPageSelect: ");
            sb2.append(this.LJIILIIL);
            LJJIIJZLJL(StringBuilderCache.release(sb2));
        }
        LJJIIJZLJL("FeedPlayProgressParam openAd");
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019c  */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus] */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus] */
    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.ss.android.ugc.aweme.kiwi.presenter.QContext r18, com.ss.android.ugc.aweme.feed.model.VideoItemParams r19, com.ss.android.ugc.aweme.feed.model.Aweme r20) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.LVideoBottomActionDelegate.LJIILL(com.ss.android.ugc.aweme.kiwi.presenter.QContext, com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
