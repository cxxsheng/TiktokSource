package com.bytedance.android.xr.business.effect.panel.view;

import X.C1814920xDj;
import X.C1818740xJt;
import X.C1818770xJw;
import X.C1822360xPj;
import X.C1823030xQo;
import X.C707800Rip;
import X.C709000Rkl;
import X.InterfaceC691960QyN;
import X.InterfaceC700130RRo;
import X.InterfaceC708930Rke;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.effect.impl.XrStickerFilterByLabelsSetting;
import com.bytedance.android.xr.interaction.model.XRStickerState;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XRStickerListViewModel extends C707800Rip {
    public C1818770xJw p;
    public Function0<Boolean> q;
    public long r;
    public C1818740xJt s;

    /* renamed from: t, reason: collision with root package name */
    public String f7363t;
    public final MutableLiveData<Map<String, XRStickerState>> u;
    public final MutableLiveData<Pair<Effect, XRStickerState>> v;

    @Override // X.C707800Rip, com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    static {
        new Object() { // from class: X.0xKG
        };
    }

    @Override // X.C707800Rip
    public final Map<String, String> cl1() {
        JSONObject jSONObjectLIZIZ = XrStickerFilterByLabelsSetting.LIZIZ();
        if (jSONObjectLIZIZ != null) {
            return MapsKt__MapsJVMKt.mapOf(new Pair("filter_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ)));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
    public final Pair<CommonDataState, Integer> getStateOrUnknown(Effect data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.q.invoke().booleanValue()) {
            return el1(data);
        }
        return super.getStateOrUnknown(data);
    }

    @Override // X.C707800Rip, X.InterfaceC1825220xUL
    public final void loadData(final String categoryKey) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        getListDataInternal().observe(getLifecycleOwner(), new Observer() { // from class: X.0xQv
            /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
            /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChanged(java.lang.Object r11) {
                /*
                    Method dump skipped, instructions count: 271
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1823100xQv.onChanged(java.lang.Object):void");
            }
        });
        super.loadData(categoryKey);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, X.InterfaceC1825220xUL
    public final void requestSelectSticker(final C709000Rkl<Effect> request) {
        Function1<? super Function0<Unit>, Unit> function1;
        Intrinsics.checkNotNullParameter(request, "request");
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XRStickerListViewModel$requestSelectSticker$stickerSelect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:59:0x0191  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 426
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.effect.panel.view.XRStickerListViewModel$requestSelectSticker$stickerSelect$1.invoke():java.lang.Object");
            }
        };
        C1814920xDj.LIZ.getClass();
        if (C1814920xDj.LIZ()) {
            C1818740xJt c1818740xJt = this.s;
            if (c1818740xJt != null && (function1 = c1818740xJt.LJ) != null) {
                function1.invoke(new Function0<Unit>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XRStickerListViewModel.requestSelectSticker.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        function0.invoke();
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        function0.invoke();
    }

    public final Pair<CommonDataState, Integer> el1(Effect effect) {
        int i;
        XRStickerState xRStickerState;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Map<String, XRStickerState> value = this.u.getValue();
        if (value != null && (xRStickerState = value.get(effect.getEffectId())) != null) {
            i = C1823030xQo.LIZ[xRStickerState.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return TuplesKt.to(CommonDataState.UNKNOWN, 0);
                }
                return TuplesKt.to(CommonDataState.DOWNLOAD_SUCCESS, 0);
            }
            return TuplesKt.to(CommonDataState.DOWNLOADING, 0);
        }
        return TuplesKt.to(CommonDataState.NOT_DOWNLOAD, 0);
    }

    public final void fl1(Effect effect, XRStickerState state) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(state, "state");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(effect.getEffectId(), state);
        C1822360xPj.LJ(this.u, linkedHashMap);
        C1822360xPj.LJ(this.v, new Pair(effect, state));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XRStickerListViewModel(StickerCategoryFragment lifecycleOwner, InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN clickController, InterfaceC708930Rke tagHandler) {
        super(lifecycleOwner, stickerDataManager, clickController, tagHandler, null, false, 48);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(clickController, "clickController");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        this.q = (XRStickerListViewModel$remoteMode$1) new Function0<Boolean>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XRStickerListViewModel$remoteMode$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.FALSE;
            }
        };
        this.r = -1L;
        this.u = new MutableLiveData<>();
        this.v = new MutableLiveData<>();
    }
}
