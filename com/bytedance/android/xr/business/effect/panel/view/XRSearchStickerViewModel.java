package com.bytedance.android.xr.business.effect.panel.view;

import X.C0G6P;
import X.C1370200leR;
import X.C1814920xDj;
import X.C1818740xJt;
import X.C1818770xJw;
import X.C1822360xPj;
import X.C1823040xQp;
import X.C709000Rkl;
import X.InterfaceC691960QyN;
import X.InterfaceC700130RRo;
import Y.AObjectS111S1100000_36;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.effect.impl.XrStickerFilterByLabelsSetting;
import com.bytedance.android.xr.interaction.model.XRStickerState;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel;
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
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XRSearchStickerViewModel extends SearchStickerViewModel {
    public C1818770xJw H;
    public Function0<Boolean> I;

    /* renamed from: J, reason: collision with root package name */
    public long f7362J;
    public C1818740xJt K;
    public final MutableLiveData<Map<String, XRStickerState>> L;
    public final MutableLiveData<Pair<Effect, XRStickerState>> M;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel, X.C707800Rip, com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C707800Rip
    public final Map<String, String> cl1() {
        JSONObject jSONObjectLIZIZ = XrStickerFilterByLabelsSetting.LIZIZ();
        if (jSONObjectLIZIZ != null) {
            return MapsKt__MapsJVMKt.mapOf(new Pair("filter_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ)));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel, X.InterfaceC1825430xUg
    public final void Jw0(C0G6P request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Map<String, String> mapCl1 = cl1();
        if (mapCl1 != null) {
            request.LJFF.putAll(mapCl1);
        }
        super.Jw0(request);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel, X.C707800Rip, X.InterfaceC1825220xUL
    public final void loadData(String categoryKey) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        getListDataInternal().observe(getLifecycleOwner(), new AObjectS111S1100000_36(this, categoryKey, 1));
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, X.InterfaceC1825220xUL
    public final void requestSelectSticker(C709000Rkl<Effect> request) {
        Function1<? super Function0<Unit>, Unit> function1;
        Intrinsics.checkNotNullParameter(request, "request");
        ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36((C709000Rkl) request, (C709000Rkl<Effect>) this, (XRSearchStickerViewModel) 12);
        C1814920xDj.LIZ.getClass();
        if (C1814920xDj.LIZ()) {
            C1818740xJt c1818740xJt = this.K;
            if (c1818740xJt != null && (function1 = c1818740xJt.LJ) != null) {
                function1.invoke(new ALambdaS867S0100000_36(aLambdaS561S0200000_36, (Function0<Unit>) 46));
            }
        } else {
            aLambdaS561S0200000_36.invoke();
        }
        gl1(request.LIZ, XRStickerState.LOADING);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
    public final Pair<CommonDataState, Integer> getStateOrUnknown(Effect data) {
        int i;
        XRStickerState xRStickerState;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.I.invoke().booleanValue()) {
            Map<String, XRStickerState> value = this.L.getValue();
            if (value != null && (xRStickerState = value.get(data.getEffectId())) != null) {
                i = C1823040xQp.LIZ[xRStickerState.ordinal()];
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
        return super.getStateOrUnknown(data);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005a A[PHI: r2
      0x005a: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:28:0x0055, B:30:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dl1(com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2> r9) throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r0 = "wrapper"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            super.dl1(r9)
            M r1 = r9.LIZ
            com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2 r1 = (com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2) r1
            r7 = 0
            if (r1 == 0) goto L6f
            com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel r0 = r1.getData()
            if (r0 == 0) goto L6f
            java.util.List r0 = r0.getEffectList()
        L19:
            java.util.List r0 = X.C695640RAh.LIZ(r0)
            if (r1 == 0) goto L97
            r4 = 1
            if (r0 == 0) goto L97
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L97
            X.0G6P r0 = r8.w
            if (r0 == 0) goto L97
            boolean r0 = r0.LJI
            if (r0 == 0) goto L6c
            java.lang.String r6 = "search_sug"
        L32:
            X.0xDp r1 = X.C1814980xDp.LIZ
            X.0xHu r0 = X.C1817510xHu.LIZ
            com.bytedance.android.xr.group.room.XrRoomInfo r3 = X.C1817510xHu.LIZJ()
            r1.getClass()
            java.lang.String r0 = X.C1817500xHt.LIZ
            if (r3 == 0) goto L6a
            boolean r0 = r3.LJJIIZI()
            if (r0 != r4) goto L6a
            r0 = 1
        L48:
            java.lang.String r2 = "0"
            java.lang.String r5 = "1"
            if (r0 == 0) goto L68
            r1 = r5
        L4f:
            if (r3 == 0) goto L62
            boolean r0 = r3.LJJIIZ()
            if (r0 != r4) goto L5a
            r2 = r5
            if (r3 == 0) goto L62
        L5a:
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r3.LIZJ
            if (r0 == 0) goto L62
            java.lang.String r7 = r0.getRoomId()
        L62:
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            goto L71
        L68:
            r1 = r2
            goto L4f
        L6a:
            r0 = 0
            goto L48
        L6c:
            java.lang.String r6 = "normal_search"
            goto L32
        L6f:
            r0 = r7
            goto L19
        L71:
            java.lang.String r0 = "is_answer"
            r4.put(r0, r1)     // Catch: org.json.JSONException -> L88
            java.lang.String r0 = "is_host"
            r4.put(r0, r2)     // Catch: org.json.JSONException -> L88
            if (r7 == 0) goto L82
            java.lang.String r0 = "room_id"
            r4.put(r0, r7)     // Catch: org.json.JSONException -> L88
        L82:
            java.lang.String r0 = "search_method"
            r4.put(r0, r6)     // Catch: org.json.JSONException -> L88
            goto L92
        L88:
            r3 = move-exception
            java.lang.String r2 = "c.b.a.x.bu.ev.xr"
            java.lang.String r1 = "lvicalefseae"
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r5)
        L92:
            java.lang.String r0 = "video_call_effect_seach"
            X.C1817500xHt.LJJIIZI(r0, r4)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.effect.panel.view.XRSearchStickerViewModel.dl1(com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper):void");
    }

    public final void gl1(Effect effect, XRStickerState state) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(state, "state");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(effect.getEffectId(), state);
        C1822360xPj.LJ(this.L, linkedHashMap);
        C1822360xPj.LJ(this.M, new Pair(effect, state));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XRSearchStickerViewModel(AppCompatActivity lifecycleOwner, InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN clickController, C1370200leR tagHandler) {
        super(lifecycleOwner, stickerDataManager, clickController, tagHandler, null, false, false, null);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(clickController, "clickController");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        this.I = AFLambdaS334S0000000_36.get$arr$(74);
        this.f7362J = -1L;
        this.L = new MutableLiveData<>();
        this.M = new MutableLiveData<>();
    }
}
