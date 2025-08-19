package com.ss.android.ugc.aweme.live.multilink;

import X.C0C61;
import X.C0Q80;
import X.C1807306vk;
import X.InterfaceC15814060z;
import X.InterfaceC21043117Gg;
import X.InterfaceC908850ZeK;
import X.InterfaceC909040Zed;
import X.InterfaceC909070Zeg;
import X.InterfaceC909140Zen;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.preview.IPreviewSeiService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS104S1200000_22;
import kotlin.jvm.internal.ALambdaS62S1000000_11;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePreviewMultiLinkLoader {
    public final InterfaceC909040Zed LIZ;
    public final C0Q80 LIZIZ;
    public final InterfaceC908850ZeK LIZJ;
    public IRoom LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public final CompositeDisposable LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public InterfaceC15814060z LJIJ;

    public final boolean LIZIZ() {
        if (((Boolean) this.LJIILJJIL.getValue()).booleanValue()) {
            if (this.LJII && this.LIZ.z6() != null) {
                return true;
            }
            return false;
        }
        return this.LJII;
    }

    public final void LIZJ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (C1807306vk.LIZ(this.LJ, 2)) {
            return;
        }
        C0C61 c0c61 = new C0C61(false, "", 0L, 0L, 0L, this.LIZLLL);
        C0Q80 c0q80 = this.LIZIZ;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call onSeiUpdateFromLivePlayer, info = ");
        sb.append(c0c61);
        sb.append(", sei = ");
        sb.append(sei);
        c0q80.a8(iHashCode, "LivePreviewMultiLinkLoader", StringBuilderCache.release(sb), false);
        LIZLLL(sei, c0c61);
    }

    public final void LJ(SeiAppData seiAppData) {
        Integer numValueOf;
        Pair<Integer, Integer> seiVersionAndUILayoutForMultiLink;
        Integer second;
        String string = null;
        if (new SSettingKey<Boolean>() { // from class: X.0On1
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            numValueOf = Integer.valueOf(seiAppData.LJIIIZ());
        } else {
            numValueOf = null;
        }
        ParseSeiData parseSeiData = new ParseSeiData(seiAppData.LJIILIIL(), seiAppData.LJIIIIZZ(), seiAppData.LJIIL(), null, seiAppData.getPositionStashStatus(), "true".equals(seiAppData.LJI()), numValueOf, seiAppData.LJII(), 8);
        int seiUiLayout = parseSeiData.getSeiUiLayout();
        if (seiUiLayout <= 0) {
            int iLJIILIIL = seiAppData.LJIILIIL();
            int iLJIIL = seiAppData.LJIIL();
            IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
            if (liveService != null && (seiVersionAndUILayoutForMultiLink = liveService.getSeiVersionAndUILayoutForMultiLink(iLJIILIIL, iLJIIL)) != null && (second = seiVersionAndUILayoutForMultiLink.getSecond()) != null) {
                seiUiLayout = second.intValue();
            } else {
                seiUiLayout = 0;
            }
        }
        Integer numValueOf2 = Integer.valueOf(seiAppData.LJIILIIL());
        String strLIZJ = seiAppData.LIZJ();
        IRoom iRoom = this.LIZLLL;
        if (iRoom != null) {
            string = Long.valueOf(iRoom.getRoomId()).toString();
        }
        if (numValueOf2 != null && ((numValueOf2.intValue() == 17 || numValueOf2.intValue() == 31 || numValueOf2.intValue() == 32 || numValueOf2.intValue() == 33) && !Intrinsics.areEqual(strLIZJ, string) && seiUiLayout != this.LJFF)) {
            return;
        }
        if (seiUiLayout != this.LJFF || this.LJI != seiAppData.LJIILIIL() || this.LJIIIZ || !Intrinsics.areEqual(this.LJIIIIZZ, seiAppData.LJI())) {
            this.LIZ.ba(seiUiLayout, this.LJFF, parseSeiData);
            this.LJFF = seiUiLayout;
            this.LJI = seiAppData.LJIILIIL();
            this.LJIIIIZZ = seiAppData.LJI();
            if (this.LJIIIZ) {
                this.LJIIIZ = false;
            }
        }
    }

    public final void LIZLLL(String str, C0C61 c0c61) {
        if (!LiveSeiUtil.INSTANCE.checkSeiValid(str)) {
            return;
        }
        this.LJIIJ.add(Single.just(str).map(new AFunctionS455S0100000_22(new ALambdaS62S1000000_11(str, 5), 18)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS104S1200000_22(this, str, c0c61, 6), 231), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 602), 231)));
    }

    public LivePreviewMultiLinkLoader(InterfaceC909040Zed listener, C0Q80 configOuterProvider) {
        InterfaceC908850ZeK interfaceC908850ZeKCreateLiveSeiHelper;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(configOuterProvider, "configOuterProvider");
        this.LIZ = listener;
        this.LIZIZ = configOuterProvider;
        this.LJFF = -1;
        this.LJIIJ = new CompositeDisposable();
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(230));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(933));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(934));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(932));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(434));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(931));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(433));
        InterfaceC909070Zeg interfaceC909070Zeg = new InterfaceC909070Zeg() { // from class: X.0Zef
            @Override // X.InterfaceC909070Zeg
            public final void K(String str) {
                InterfaceC909040Zed interfaceC909040Zed;
                if (str != null && (interfaceC909040Zed = this.a.LIZ) != null) {
                    interfaceC909040Zed.K(str);
                }
            }
        };
        InterfaceC21043117Gg interfaceC21043117Gg = new InterfaceC21043117Gg() { // from class: X.0Zee
            @Override // X.InterfaceC21043117Gg
            public final void F4(String str) {
            }

            @Override // X.InterfaceC909140Zen
            public final boolean Pd(int i, int i2) {
                return true;
            }

            @Override // X.InterfaceC21043117Gg
            public final void ca(String str) {
            }

            @Override // X.InterfaceC21043117Gg
            public final void db(String str) {
            }

            @Override // X.InterfaceC21043117Gg
            public final void oa(JSONObject jSONObject) {
            }

            @Override // X.InterfaceC909140Zen
            public final void onSeiUpdated(SeiAppData seiAppData) {
            }

            @Override // X.InterfaceC21043117Gg
            public final /* synthetic */ void s7(String str) {
            }

            @Override // X.InterfaceC21043117Gg
            public final void LJLL(VideoStateSeiData videoStateSeiData) {
                InterfaceC909040Zed interfaceC909040Zed;
                if (videoStateSeiData != null && (interfaceC909040Zed = this.a.LIZ) != null) {
                    interfaceC909040Zed.LJLL(videoStateSeiData);
                }
            }
        };
        InterfaceC909140Zen interfaceC909140Zen = new InterfaceC909140Zen() { // from class: X.0Zec
            @Override // X.InterfaceC909140Zen
            public final void onSeiUpdated(SeiAppData seiAppData) {
                this.a.LJ(seiAppData);
            }

            @Override // X.InterfaceC909140Zen
            public final boolean Pd(int i, int i2) {
                boolean z;
                IRoom iRoom = this.a.LIZLLL;
                if (iRoom != null && iRoom.isLiveTypeAudio()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && i == 0) {
                    i = -1;
                } else {
                    if (i == -1) {
                    }
                    return true;
                }
                SeiAppData seiAppData = new SeiAppData();
                seiAppData.LJJIIJZLJL(i);
                seiAppData.LJJ(0);
                this.a.LJ(seiAppData);
                return true;
            }
        };
        IPreviewSeiService iPreviewSeiService = (IPreviewSeiService) ServiceManager.getService(IPreviewSeiService.class);
        if (iPreviewSeiService != null) {
            interfaceC908850ZeKCreateLiveSeiHelper = iPreviewSeiService.createLiveSeiHelper(interfaceC909140Zen, interfaceC909070Zeg, interfaceC21043117Gg);
        } else {
            interfaceC908850ZeKCreateLiveSeiHelper = null;
        }
        this.LIZJ = interfaceC908850ZeKCreateLiveSeiHelper;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.livesdkapi.depend.model.live.IRoom r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.multilink.LivePreviewMultiLinkLoader.LIZ(com.bytedance.android.livesdkapi.depend.model.live.IRoom, boolean):void");
    }
}
