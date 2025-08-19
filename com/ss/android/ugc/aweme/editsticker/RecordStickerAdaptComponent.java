package com.ss.android.ugc.aweme.editsticker;

import X.AbstractC2274651Dts;
import X.C0TMS;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.C683840QlH;
import X.C694510R5y;
import X.C731020SfB;
import X.C731040SfD;
import X.C731070SfG;
import X.C731290Sfc;
import X.C736230Sna;
import X.C737260SpF;
import X.C737920SqJ;
import X.C742790SyA;
import X.C742800SyB;
import X.C742860SyH;
import X.C743850Szs;
import X.InterfaceC682730QjU;
import X.InterfaceC682780QjZ;
import X.InterfaceC685810QoS;
import X.InterfaceC687510QrC;
import X.InterfaceC689590QuY;
import X.InterfaceC692890Qzs;
import X.InterfaceC730710Seg;
import X.InterfaceC733870Sjm;
import X.InterfaceC733880Sjn;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import X.InterfaceC741090SvQ;
import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.editsticker.delegate.RecordEditDataDelegate;
import com.ss.android.ugc.aweme.editsticker.delegate.RecordPageEventDelegate;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.property.RecordStickerEnableExp;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerApiHolder;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes10.dex */
public final class RecordStickerAdaptComponent extends UIGroupLogicComponent<EditStickerAdaptApi> implements EditStickerAdaptApi, InterfaceC730710Seg {
    public static final /* synthetic */ KProperty<Object>[] y;
    public final /* synthetic */ InterfaceC730710Seg j;
    public final EditStickerApiHolder k;
    public final Function1<EditStickerAdaptApi.StickerEnvironmentConfig, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Pair<C731290Sfc, Function0<StickerContainer>>> f9684m;
    public final C694510R5y<EditStickerAdaptApi.WindowStateChangeEvent> n;
    public final C694510R5y<Boolean> o;
    public final C694510R5y<String> p;
    public final C680150QfK q;
    public final Lazy r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final C683840QlH f9685t;
    public final Lazy u;
    public boolean v;
    public final Lazy w;
    public final C731070SfG x;

    public RecordStickerAdaptComponent() {
        throw null;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return R.layout.__res_0x7f0d2e93;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void AX() {
    }

    @Override // X.InterfaceC730710Seg
    public final void Aq0(View view, float f, float f2, float f3) {
        this.j.Aq0(view, f, f2, f3);
    }

    @Override // X.InterfaceC730710Seg
    public final void At(Effect effect, String str, StickerMobParams stickerMobParams, String str2) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.j.At(effect, str, stickerMobParams, str2);
    }

    @Override // X.InterfaceC730710Seg
    public final LiveData<String> B3() {
        return this.j.B3();
    }

    @Override // X.InterfaceC730710Seg
    public final void B71() {
        this.j.B71();
    }

    @Override // X.InterfaceC730710Seg
    public final MutableLiveData<Pair<TextStickerV2, Boolean>> BT0() {
        return this.j.BT0();
    }

    @Override // X.InterfaceC730710Seg
    public final void Ba1() {
        this.j.Ba1();
    }

    @Override // X.InterfaceC730710Seg
    public final void ER(ViewGroup.MarginLayoutParams params, int i, int i2) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.j.ER(params, i, i2);
    }

    @Override // X.InterfaceC730710Seg
    public final void Ed(BaseSticker baseSticker) {
        this.j.Ed(baseSticker);
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void Ga0(BaseSticker sticker, String packUuid, EditStickerAdaptApi.StickerEventType eventType) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
    }

    @Override // X.InterfaceC730710Seg
    public final void Gl0(boolean z) {
        this.j.Gl0(z);
    }

    @Override // X.InterfaceC730710Seg
    public final boolean IT() {
        return this.j.IT();
    }

    @Override // X.InterfaceC730710Seg
    public final boolean LJJIJLIJ() {
        return this.j.LJJIJLIJ();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final boolean LJLJJLL() {
        return false;
    }

    @Override // X.InterfaceC730710Seg
    public final void LLZILL() {
        this.j.LLZILL();
    }

    @Override // X.InterfaceC730710Seg
    public final boolean M60() {
        return this.j.M60();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final boolean Mf0() {
        return false;
    }

    @Override // X.InterfaceC730710Seg
    public final void QK() {
        this.j.QK();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void QW0(boolean z) {
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void SI0(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
    }

    @Override // X.InterfaceC730710Seg
    public final void TP(C737260SpF enterParams) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        this.j.TP(enterParams);
    }

    @Override // X.InterfaceC730710Seg
    public final boolean Ua() {
        return this.j.Ua();
    }

    @Override // X.InterfaceC730710Seg
    public final void ZS0(boolean z) {
        this.j.ZS0(z);
    }

    @Override // X.InterfaceC730710Seg
    public final void a2() {
        this.j.a2();
    }

    @Override // X.InterfaceC730710Seg
    public final void aW0() {
        this.j.aW0();
    }

    @Override // X.InterfaceC730710Seg
    public final void bO(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.j.bO(url);
    }

    @Override // X.InterfaceC730710Seg
    public final void bp0(boolean z) {
        this.j.bp0(z);
    }

    @Override // X.InterfaceC730710Seg
    public final LiveData<Function0<InterfaceC733950Sju>> ce() {
        return this.j.ce();
    }

    @Override // X.InterfaceC730710Seg
    public final boolean f10(String str) {
        return this.j.f10(str);
    }

    @Override // X.InterfaceC730710Seg
    public final void fb0(float f, float f2, float f3, View view, int i, boolean z) {
        this.j.fb0(f, f2, f3, view, i, z);
    }

    @Override // X.InterfaceC730710Seg
    public final void hc1() {
        this.j.hc1();
    }

    @Override // X.InterfaceC730710Seg
    public final InterfaceC737140Sp3 hf0() {
        return this.j.hf0();
    }

    @Override // X.InterfaceC730710Seg
    public final void i90(Context context, CustomSticker sticker, String path, StickerMobParams stickerMobParams, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(path, "path");
        this.j.i90(context, sticker, path, stickerMobParams, str);
    }

    @Override // X.InterfaceC730710Seg
    public final void init() {
        this.j.init();
    }

    @Override // X.InterfaceC730710Seg
    public final void k61(int i) {
        this.j.k61(i);
    }

    @Override // X.InterfaceC730710Seg
    public final boolean mx() {
        return this.j.mx();
    }

    @Override // X.InterfaceC730710Seg
    public final MutableLiveData<Boolean> n51() {
        return this.j.n51();
    }

    @Override // X.InterfaceC730710Seg
    public final void nK() {
        this.j.nK();
    }

    @Override // X.InterfaceC730710Seg
    public final boolean ne() {
        return this.j.ne();
    }

    @Override // X.InterfaceC730710Seg
    public final void oQ(List<String> packs) {
        Intrinsics.checkNotNullParameter(packs, "packs");
        this.j.oQ(packs);
    }

    @Override // X.InterfaceC730710Seg
    public final boolean oa1() {
        return this.j.oa1();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public void onStickerEvent(BaseSticker baseSticker, String packUuid, EditStickerAdaptApi.StickerEventType eventType) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
    }

    @Override // X.InterfaceC730710Seg
    public final void qi1() {
        this.j.qi1();
    }

    @Override // X.InterfaceC730710Seg
    public final void qr0(boolean z) {
        this.j.qr0(z);
    }

    @Override // X.InterfaceC730710Seg
    public final void xW0(C737920SqJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.j.xW0(params);
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void yL0(InterfaceC741090SvQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final MutableLiveData Ak() {
        return this.f9684m;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y K71() {
        return this.o;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y U71() {
        return this.p;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final InterfaceC733870Sjm hT0() {
        return this.x;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y rO0() {
        return this.n;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y Br0() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y Qi0() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y Ri0() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y Rt0() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y TI() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y a70() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y iR() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y jo0() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final InterfaceC733880Sjn x60() {
        return new InterfaceC733880Sjn() { // from class: X.0SfF
            @Override // X.InterfaceC733880Sjn
            public final void LIZIZ(C733600SjL textSticker) {
                Intrinsics.checkNotNullParameter(textSticker, "textSticker");
            }

            @Override // X.InterfaceC733880Sjn
            public final void LIZ(C733600SjL textSticker, int i) {
                Intrinsics.checkNotNullParameter(textSticker, "textSticker");
            }

            @Override // X.InterfaceC733880Sjn
            public final void LIZJ(C733600SjL textSticker, EditStickerAdaptApi.StickerEventType eventType) {
                Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                Intrinsics.checkNotNullParameter(eventType, "eventType");
            }
        };
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.q.getValue(this, y[0]);
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final IEditPageEventsDelegate jy() {
        return (RecordPageEventDelegate) this.w.getValue();
    }

    public final void D0() {
        if (this.v) {
            return;
        }
        this.v = true;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new RecordStickerAdaptComponent$realInit$1(this, null), 2, null);
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final EditStickerAdaptApi.StickerEnvironmentConfig F41() {
        EditStickerAdaptApi.StickerEnvironmentConfig.PageType curPage = ((EditStickerAdaptApi.StickerEnvironmentConfig) this.u.getValue()).LIZ;
        Intrinsics.checkNotNullParameter(curPage, "curPage");
        return new EditStickerAdaptApi.StickerEnvironmentConfig(curPage);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordStickerAdaptComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordStickerAdaptComponent.class, "recordFlashMobStickerApi", "getRecordFlashMobStickerApi()Lcom/ss/android/ugc/aweme/interactsticker/flashmob/RecordFlashMobStickerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C743850Szs.LIZJ.LJIILLIIL("RecordStickerAdapt", "onCreate", "record page");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new AnonymousClass1(null), 2, null);
        whenReady(this, InterfaceC682730QjU.class, new ALambdaS900S0100000_16(this, 251));
        whenReady(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 252));
        whenReady(this, InterfaceC685810QoS.class, new ALambdaS900S0100000_16(this, 253));
        whenReady(this, InterfaceC689590QuY.class, new ALambdaS900S0100000_16(this, 254));
        whenReady(this, InterfaceC687510QrC.class, new ALambdaS900S0100000_16(this, 255));
    }

    @Override // X.InterfaceC730710Seg
    public final C731040SfD OA() {
        InterfaceC730710Seg interfaceC730710Seg;
        C731040SfD c731040SfD;
        Integer numValueOf;
        List<InteractStickerStruct> list;
        List<StickerItemModel> list2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strQf = ((RecordEditDataDelegate) ((RecordPageEventDelegate) this.w.getValue()).b.getValue()).qf();
        InteractTrackPage interactTrackPage = InteractTrackPage.TRACK_PAGE_EDIT;
        List<InteractStickerStruct> listLJIILJJIL = C0TMS.LJIILJJIL(strQf, interactTrackPage);
        int i = 0;
        if ((!ne() && (listLJIILJJIL == null || listLJIILJJIL.isEmpty())) || (interfaceC730710Seg = (InterfaceC730710Seg) this.k.LIZ) == null || (c731040SfD = interfaceC730710Seg.OA()) == null) {
            c731040SfD = new C731040SfD(i);
        }
        Pair pair = TuplesKt.to(c731040SfD, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cost:");
        sb.append(((Number) pair.getSecond()).longValue());
        sb.append("ms, text sticker size:");
        C731040SfD c731040SfD2 = (C731040SfD) pair.getFirst();
        Integer numValueOf2 = null;
        if (c731040SfD2 != null && (list2 = c731040SfD2.LIZ) != null) {
            numValueOf = Integer.valueOf(list2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" interact sticker size:");
        C731040SfD c731040SfD3 = (C731040SfD) pair.getFirst();
        if (c731040SfD3 != null && (list = c731040SfD3.LIZIZ) != null) {
            numValueOf2 = Integer.valueOf(list.size());
        }
        sb.append(numValueOf2);
        c743850Szs.LJIILLIIL("RecordStickerAdapt", "dumpNativeStickerDataSnapshot", StringBuilderCache.release(sb));
        C731040SfD c731040SfD4 = (C731040SfD) pair.getFirst();
        List<InteractStickerStruct> list3 = c731040SfD4.LIZIZ;
        List<InteractStickerStruct> listEmptyList = c731040SfD4.LIZJ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ((RecordEditDataDelegate) ((RecordPageEventDelegate) this.w.getValue()).b.getValue()).LJZI(C0TMS.LJIJI(((RecordEditDataDelegate) ((RecordPageEventDelegate) this.w.getValue()).b.getValue()).mo829if(), new ArrayList(CollectionsKt___CollectionsKt.plus((Collection) list3, (Iterable) listEmptyList)), interactTrackPage));
        return c731040SfD4;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final RectF F91(boolean z) {
        return new RectF();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final InterfaceC733950Sju M6(String curPackUuid) {
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        UIGroupLogicComponent.x0(this, new ALambdaS901S0100000_17(this, 66));
        UIGroupLogicComponent.t0(this, new ALambdaS490S0200000_17(childComponentsContainer, this, 46));
        ObjectContainer objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(childComponentsContainer);
        if (objectContainerLJIIIIZZ != null) {
            this.k.LIZ = objectContainerLJIIIIZZ.LJII(null, InterfaceC730710Seg.class);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.editsticker.RecordStickerAdaptComponent$onCreate$1", f = "RecordStickerAdaptComponent.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.editsticker.RecordStickerAdaptComponent$onCreate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecordStickerAdaptComponent.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            QuestionInfoModel questionInfoModel;
            Integer numValueOf;
            Integer numValueOf2;
            CommentVideoModel commentVideoModel;
            Integer numValueOf3;
            Integer numValueOf4;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(32L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            RecordStickerAdaptComponent recordStickerAdaptComponent = RecordStickerAdaptComponent.this;
            recordStickerAdaptComponent.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI = AVScreenAdaptPresenter.LIZ.LJIIJJI(9, 16, null, null, true);
            if (RecordStickerEnableExp.LIZIZ() && (commentVideoModel = recordStickerAdaptComponent.getShortVideoContext().s) != null) {
                if (commentVideoModel.getX() == -1.0f || commentVideoModel.getY() == -1.0f) {
                    commentVideoModel.setX(C736230Sna.LIZ(16.0f) - marginLayoutParamsLJIIJJI.leftMargin);
                    commentVideoModel.setY(C736230Sna.LIZ(96.0f));
                }
                Activity activityLJ = C2274291DtI.LJ(recordStickerAdaptComponent);
                CommentVideoModel commentVideoModel2 = recordStickerAdaptComponent.getShortVideoContext().s;
                Intrinsics.checkNotNullExpressionValue(commentVideoModel2, "commentVideoModel");
                C742790SyA c742790SyALIZ = C742860SyH.LIZ(activityLJ, commentVideoModel2);
                c742790SyALIZ.LJJIJ(commentVideoModel, null);
                c742790SyALIZ.measure(View.MeasureSpec.makeMeasureSpec(marginLayoutParamsLJIIJJI.width, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(marginLayoutParamsLJIIJJI.height, Integer.MIN_VALUE));
                if (c742790SyALIZ.getDrawView() != null) {
                    commentVideoModel.setCenterX(((r13.getMeasuredWidth() * 0.5f) + commentVideoModel.getX()) / marginLayoutParamsLJIIJJI.width);
                    commentVideoModel.setCenterY(((r13.getMeasuredHeight() * 0.5f) + commentVideoModel.getY()) / marginLayoutParamsLJIIJJI.height);
                }
                C743850Szs c743850Szs = C743850Szs.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("commentModel x:");
                sb.append(commentVideoModel.getX());
                sb.append(" y:");
                sb.append(commentVideoModel.getY());
                sb.append(" centerX:");
                sb.append(commentVideoModel.getCenterX());
                sb.append(" centerY:");
                sb.append(commentVideoModel.getCenterY());
                sb.append(" widht:");
                View drawView = c742790SyALIZ.getDrawView();
                if (drawView != null) {
                    numValueOf3 = Integer.valueOf(drawView.getMeasuredWidth());
                } else {
                    numValueOf3 = null;
                }
                sb.append(numValueOf3);
                sb.append(" height:");
                View drawView2 = c742790SyALIZ.getDrawView();
                if (drawView2 != null) {
                    numValueOf4 = Integer.valueOf(drawView2.getMeasuredHeight());
                } else {
                    numValueOf4 = null;
                }
                sb.append(numValueOf4);
                c743850Szs.LJIILIIL("RecordStickerAdapt", "preProcess", StringBuilderCache.release(sb));
            }
            if (((ArrayList) RecordStickerEnableExp.LIZIZ.getValue()).contains(26) && (questionInfoModel = recordStickerAdaptComponent.getShortVideoContext().f12359t) != null) {
                if (questionInfoModel.getX() == -1.0f || questionInfoModel.getY() == -1.0f) {
                    questionInfoModel.setX(C736230Sna.LIZ(16.0f) - marginLayoutParamsLJIIJJI.leftMargin);
                    questionInfoModel.setY(C736230Sna.LIZ(96.0f));
                }
                C742800SyB c742800SyB = new C742800SyB(C2274291DtI.LJ(recordStickerAdaptComponent), null);
                c742800SyB.LJJIIZI(questionInfoModel, null);
                c742800SyB.measure(View.MeasureSpec.makeMeasureSpec(marginLayoutParamsLJIIJJI.width, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(marginLayoutParamsLJIIJJI.height, Integer.MIN_VALUE));
                if (c742800SyB.getDrawView() != null) {
                    questionInfoModel.setCenterX(((r15.getMeasuredWidth() * 0.5f) + questionInfoModel.getX()) / marginLayoutParamsLJIIJJI.width);
                    questionInfoModel.setCenterY(((r15.getMeasuredHeight() * 0.5f) + questionInfoModel.getY()) / marginLayoutParamsLJIIJJI.height);
                }
                C743850Szs c743850Szs2 = C743850Szs.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("commentModel x:");
                sb2.append(questionInfoModel.getX());
                sb2.append(" y:");
                sb2.append(questionInfoModel.getY());
                sb2.append(" centerX:");
                sb2.append(questionInfoModel.getCenterX());
                sb2.append(" centerY:");
                sb2.append(questionInfoModel.getCenterY());
                sb2.append(" widht:");
                View drawView3 = c742800SyB.getDrawView();
                if (drawView3 != null) {
                    numValueOf = Integer.valueOf(drawView3.getMeasuredWidth());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                sb2.append(" height:");
                View drawView4 = c742800SyB.getDrawView();
                if (drawView4 != null) {
                    numValueOf2 = Integer.valueOf(drawView4.getMeasuredHeight());
                } else {
                    numValueOf2 = null;
                }
                sb2.append(numValueOf2);
                c743850Szs2.LJIILIIL("RecordStickerAdapt", "preProcess", StringBuilderCache.release(sb2));
            }
            RecordStickerAdaptComponent recordStickerAdaptComponent2 = RecordStickerAdaptComponent.this;
            InterfaceC682780QjZ interfaceC682780QjZ = (InterfaceC682780QjZ) recordStickerAdaptComponent2.findReadyComponent(recordStickerAdaptComponent2, InterfaceC682730QjU.class);
            if (interfaceC682780QjZ != null && interfaceC682780QjZ.Ey0()) {
                return Unit.INSTANCE;
            }
            RecordStickerAdaptComponent.this.D0();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0SfG] */
    public RecordStickerAdaptComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer, Function1 configBuilder) {
        EditStickerApiHolder editStickerApiHolder = new EditStickerApiHolder();
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(configBuilder, "configBuilder");
        super(parentScene, diContainer);
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(InterfaceC730710Seg.class.getClassLoader(), new Class[]{InterfaceC730710Seg.class}, new C731020SfB(editStickerApiHolder));
        if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
            this.j = (InterfaceC730710Seg) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
            this.k = editStickerApiHolder;
            this.l = configBuilder;
            this.f9684m = new MutableLiveData<>();
            this.n = new C694510R5y<>();
            this.o = new C694510R5y<>();
            this.p = new C694510R5y<>();
            this.q = C680170QfM.LIZ(this.b, ShortVideoContext.class);
            this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 75));
            this.s = "RecordStickerAdapt";
            this.f9685t = new C683840QlH(this.b);
            this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 86));
            this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(diContainer, 88));
            this.x = new InterfaceC733870Sjm() { // from class: X.0SfG
                @Override // X.InterfaceC733870Sjm
                public final void LIZJ(TextStickerV2 textSticker) {
                    Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                }

                @Override // X.InterfaceC733870Sjm
                public final void LIZ(TextStickerV2 textSticker, int i) {
                    Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                }

                @Override // X.InterfaceC733870Sjm
                public final void LIZIZ(TextStickerV2 textSticker, EditStickerAdaptApi.StickerEventType eventType) {
                    Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                }
            };
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerApiV2");
    }
}
