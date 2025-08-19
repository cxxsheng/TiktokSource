package com.ss.android.ugc.aweme.feed.widget.activities.pk;

import X.AbstractC924270a3C;
import X.C0BH7;
import X.C1EWD;
import X.C916540Zqj;
import X.C920700ZxR;
import X.C922050Zzc;
import X.C924170a32;
import X.C924440a3T;
import X.C924450a3U;
import X.InterfaceC1616790s4A;
import X.InterfaceC921980ZzV;
import X.InterfaceC924260a3B;
import X.InterfaceC924290a3E;
import Y.AConsumerS109S0100000_22;
import android.os.Bundle;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData;
import com.bytedance.android.livesdkapi.depend.model.live.PortraitData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.livesdk.preview.activities.PreviewViewShowingStatus;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.feed.activities.PreviewActivitiesConfigType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.activities.pk.PreviewActivitiesPkController;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewActivitiesPkController implements InterfaceC924260a3B {
    public static final /* synthetic */ int LJIIJ = 0;
    public final PreviewActivitiesPkConfig LIZ;
    public int LIZIZ;
    public Disposable LIZJ;
    public final InterfaceC924290a3E LIZLLL;
    public PreviewPromotionSyncData LJ;
    public Disposable LJFF;
    public Disposable LJI;
    public boolean LJII;
    public Disposable LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.InterfaceC924260a3B
    public final void LIZ() {
    }

    @Override // X.InterfaceC924260a3B
    public final void LJI() {
    }

    @Override // X.InterfaceC924260a3B
    public final boolean LJII() {
        return true;
    }

    @Override // X.InterfaceC924260a3B
    public final void onBind() {
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZIZ() {
        clear();
    }

    public final Keva LJIIJJI() {
        return (Keva) this.LJIIIZ.getValue();
    }

    public final String LJIIL() {
        Integer type;
        PreviewPromotionSyncData previewPromotionSyncData = this.LJ;
        if (previewPromotionSyncData != null && (type = previewPromotionSyncData.getType()) != null && type.intValue() == 999) {
            return "pk";
        }
        return "giftwall";
    }

    @Override // X.InterfaceC924260a3B
    public final void clear() {
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ = null;
        Disposable disposable2 = this.LJFF;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LJFF = null;
    }

    @Override // X.InterfaceC924260a3B
    public final void unBind() {
        this.LIZLLL.je(this.LIZ, false);
        this.LIZIZ = 0;
        clear();
        this.LJ = null;
        this.LJII = false;
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZLLL() {
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        C920700ZxR c920700ZxR2;
        C924170a32 c924170a322;
        C922050Zzc c922050ZzcC3 = this.LIZLLL.C3();
        PreviewViewShowingStatus previewViewShowingStatus = null;
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC3) != null && (c924170a322 = c920700ZxR2.LJIL) != null) {
            previewViewShowingStatus = c924170a322.LJIIIIZZ;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
            LJIIIZ();
            this.LIZLLL.je(this.LIZ, true);
            C922050Zzc c922050ZzcC32 = this.LIZLLL.C3();
            if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC32) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
                PreviewViewShowingStatus previewViewShowingStatus2 = PreviewViewShowingStatus.SHOWED;
                Intrinsics.checkNotNullParameter(previewViewShowingStatus2, "<set-?>");
                c924170a32.LJIIIIZZ = previewViewShowingStatus2;
            }
        }
        clear();
    }

    @Override // X.InterfaceC924260a3B
    public final void LJFF() {
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        C922050Zzc c922050ZzcC3 = this.LIZLLL.C3();
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC3) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
            PreviewViewShowingStatus previewViewShowingStatus = PreviewViewShowingStatus.SHOWING;
            Intrinsics.checkNotNullParameter(previewViewShowingStatus, "<set-?>");
            c924170a32.LJIIIIZZ = previewViewShowingStatus;
        }
        LJIIJ();
        C0BH7 c0bh7LJ = this.LIZ.LJ();
        if (c0bh7LJ != null) {
            c0bh7LJ.LIZ(this.LJ);
        }
        int i = BottomGuideWidget.B;
        C916540Zqj.LIZJ(this.LIZLLL.getAweme(), this.LIZLLL.Tc(), 1, MapsKt__MapsKt.hashMapOf(TuplesKt.to("guide_type", LJIIL())));
        this.LIZLLL.Tc().q.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0a3O
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "PreviewActivitiesPkController";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                C920700ZxR c920700ZxR2;
                C924170a32 c924170a322;
                Intrinsics.checkNotNullParameter(params, "params");
                List<String> list = C909400ZfD.LIZ;
                Bundle bundle = new Bundle();
                PreviewActivitiesPkController previewActivitiesPkController = this.LIZ;
                C922050Zzc c922050ZzcC32 = previewActivitiesPkController.LIZLLL.C3();
                PreviewViewShowingStatus previewViewShowingStatus2 = null;
                if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC32) != null && (c924170a322 = c920700ZxR2.LJIL) != null) {
                    previewViewShowingStatus2 = c924170a322.LJIIIIZZ;
                }
                if (previewViewShowingStatus2 == PreviewViewShowingStatus.SHOWING) {
                    bundle.putString("guide_type", previewActivitiesPkController.LJIIL());
                }
                C909400ZfD.LIZ(params, bundle);
            }
        });
    }

    public final void LJIIJ() {
        long jLJI;
        Integer type;
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJI = null;
        PreviewPromotionSyncData previewPromotionSyncData = this.LJ;
        if (previewPromotionSyncData != null && (type = previewPromotionSyncData.getType()) != null && type.intValue() == 999) {
            jLJI = C924450a3U.LIZ().LJI();
        } else {
            jLJI = C924440a3T.LIZ().LJI();
        }
        this.LJI = Observable.timer(jLJI, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 459), 170));
    }

    @Override // X.InterfaceC924260a3B
    public final void LJIILLIIL() {
        int i = BottomGuideWidget.B;
        C916540Zqj.LIZJ(this.LIZLLL.getAweme(), this.LIZLLL.Tc(), 2, MapsKt__MapsKt.hashMapOf(TuplesKt.to("click_type", "pk"), TuplesKt.to("guide_type", LJIIL())));
        this.LJII = true;
        EnterRoomManager enterRoomManager = this.LIZLLL.Tc().q;
        enterRoomManager.getClass();
        EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
        executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0a3K
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "act_pk_enter";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                boolean z;
                Integer type;
                Integer type2;
                Intrinsics.checkNotNullParameter(params, "params");
                if (this.LIZ.LJ == null) {
                    return;
                }
                List<String> list = C909400ZfD.LIZ;
                C909400ZfD.LIZJ(params, TuplesKt.to("is_preview_guide", ProfileManager.VERSION));
                PreviewPromotionSyncData previewPromotionSyncData = this.LIZ.LJ;
                if (previewPromotionSyncData != null && (type2 = previewPromotionSyncData.getType()) != null && type2.intValue() == 999) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Bundle bundle = params.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    bundle.putBoolean("live.intent.extra.OPEN_GIFT_PANEL", true);
                    bundle.putString("live.intent.extra.extra_GIFT_SHOW_FROM", "live_cell_pk");
                    params.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
                    this.LIZ.LJIIJJI().storeInt("PREVIEW_ACT_PK_NOT_CLICK_TIME", 0);
                    C1EWD.LIZJ(4, "LivePreviewActPK_", "点击PK进房  清空频控");
                } else {
                    PreviewPromotionSyncData previewPromotionSyncData2 = this.LIZ.LJ;
                    if (previewPromotionSyncData2 != null && (type = previewPromotionSyncData2.getType()) != null && type.intValue() == 998) {
                        params.putString("extra_live_enter_room_handle_schema", C924440a3T.LIZ().LJ());
                        this.LIZ.LJIIJJI().storeInt("PREVIEW_ACT_EXHIBITION_NOT_CLICK_TIME", 0);
                        C1EWD.LIZJ(4, "LivePreviewActPK_", "点击展馆进房  清空频控");
                    }
                }
                Disposable disposable = this.LIZ.LJI;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.LIZ.LJI = null;
            }
        });
        executeManager.LIZ(null);
    }

    public final void LJIIIZ() {
        boolean z;
        Integer type;
        long jLongValue;
        long jLongValue2;
        Integer type2;
        PreviewPromotionSyncData previewPromotionSyncData = this.LJ;
        int i = 0;
        if (previewPromotionSyncData != null && (type2 = previewPromotionSyncData.getType()) != null && type2.intValue() == 999) {
            z = true;
        } else {
            z = false;
        }
        long jLongValue3 = 4;
        if (z) {
            int i2 = LJIIJJI().getInt("PREVIEW_ACT_PK_NOT_CLICK_TIME", 0) + 1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PK未点击次数加一  当前为");
            sb.append(i2);
            C1EWD.LIZJ(4, "LivePreviewActPK_", StringBuilderCache.release(sb));
            long j = i2;
            Long lLIZJ = C924450a3U.LIZ().LIZJ();
            if (lLIZJ != null) {
                jLongValue2 = lLIZJ.longValue();
            } else {
                jLongValue2 = 4;
            }
            if (j >= jLongValue2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PK未点击达到");
                Long lLIZJ2 = C924450a3U.LIZ().LIZJ();
                if (lLIZJ2 != null) {
                    jLongValue3 = lLIZJ2.longValue();
                }
                sb2.append(jLongValue3);
                sb2.append("  触发频控");
                C1EWD.LIZJ(4, "LivePreviewActPK_", StringBuilderCache.release(sb2));
                LJIIJJI().storeLong("PREVIEW_ACT_PK_DOT_SHOW_DAYS", System.currentTimeMillis());
            } else {
                i = i2;
            }
            LJIIJJI().storeInt("PREVIEW_ACT_PK_NOT_CLICK_TIME", i);
            return;
        }
        PreviewPromotionSyncData previewPromotionSyncData2 = this.LJ;
        if (previewPromotionSyncData2 == null || (type = previewPromotionSyncData2.getType()) == null || type.intValue() != 998) {
            return;
        }
        int i3 = LJIIJJI().getInt("PREVIEW_ACT_EXHIBITION_NOT_CLICK_TIME", 0) + 1;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("EXHIBITION未点击次数加一  当前为");
        sb3.append(i3);
        C1EWD.LIZJ(4, "LivePreviewActPK_", StringBuilderCache.release(sb3));
        long j2 = i3;
        Long lLIZJ3 = C924440a3T.LIZ().LIZJ();
        if (lLIZJ3 != null) {
            jLongValue = lLIZJ3.longValue();
        } else {
            jLongValue = 4;
        }
        if (j2 >= jLongValue) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("EXHIBITION未点击达到");
            Long lLIZJ4 = C924440a3T.LIZ().LIZJ();
            if (lLIZJ4 != null) {
                jLongValue3 = lLIZJ4.longValue();
            }
            sb4.append(jLongValue3);
            sb4.append("  触发频控");
            C1EWD.LIZJ(4, "LivePreviewActPK_", StringBuilderCache.release(sb4));
            LJIIJJI().storeLong("PREVIEW_ACT_EXHIBITION_DOT_SHOW_DAYS", System.currentTimeMillis());
        } else {
            i = i3;
        }
        LJIIJJI().storeInt("PREVIEW_ACT_EXHIBITION_NOT_CLICK_TIME", i);
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZJ() {
        PreviewViewShowingStatus previewViewShowingStatus;
        Room roomLIZ;
        Long pkPaid;
        Long exhibitionPaid;
        PreviewExposeData previewExposeData;
        PreviewExposeData previewExposeData2;
        PortraitData portraitData;
        Long exhibitionPaid2;
        PreviewViewShowingStatus previewViewShowingStatus2;
        boolean z;
        PortraitData portraitData2;
        Long exhibitionPaid3;
        long jLongValue;
        long jLJII;
        PortraitData portraitData3;
        Long pkPaid2;
        long jLongValue2;
        PortraitData portraitData4;
        Long pkPaid3;
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        PortraitData portraitData5;
        Long pkPaid4;
        PreviewExposeData previewExposeData3;
        PortraitData portraitData6;
        PreviewExposeData previewExposeData4;
        PortraitData portraitData7;
        C920700ZxR c920700ZxR2;
        C924170a32 c924170a322;
        C922050Zzc c922050ZzcC3 = this.LIZLLL.C3();
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC3) != null && (c924170a322 = c920700ZxR2.LJIL) != null) {
            previewViewShowingStatus = c924170a322.LJIIIIZZ;
        } else {
            previewViewShowingStatus = null;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWED) {
            return;
        }
        Aweme aweme = this.LIZLLL.getAweme();
        if (aweme != null) {
            roomLIZ = AwemeUtilsKt.LIZ(aweme);
        } else {
            roomLIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pk画像 ");
        if (roomLIZ != null && (previewExposeData4 = roomLIZ.exposeData) != null && (portraitData7 = previewExposeData4.getPortraitData()) != null) {
            pkPaid = portraitData7.getPkPaid();
        } else {
            pkPaid = null;
        }
        sb.append(pkPaid);
        sb.append("  展馆画像");
        if (roomLIZ != null && (previewExposeData3 = roomLIZ.exposeData) != null && (portraitData6 = previewExposeData3.getPortraitData()) != null) {
            exhibitionPaid = portraitData6.getExhibitionPaid();
        } else {
            exhibitionPaid = null;
        }
        sb.append(exhibitionPaid);
        C1EWD.LIZJ(4, "LivePreviewActPK_", StringBuilderCache.release(sb));
        if (roomLIZ != null && (((previewExposeData = roomLIZ.exposeData) != null && (portraitData5 = previewExposeData.getPortraitData()) != null && (pkPaid4 = portraitData5.getPkPaid()) != null && pkPaid4.longValue() == 1) || ((previewExposeData2 = roomLIZ.exposeData) != null && (portraitData = previewExposeData2.getPortraitData()) != null && (exhibitionPaid2 = portraitData.getExhibitionPaid()) != null && exhibitionPaid2.longValue() == 1))) {
            C922050Zzc c922050ZzcC32 = this.LIZLLL.C3();
            if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC32) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
                previewViewShowingStatus2 = c924170a32.LJIIIIZZ;
            } else {
                previewViewShowingStatus2 = null;
            }
            if (previewViewShowingStatus2 == PreviewViewShowingStatus.NOT_SHOW) {
                PreviewExposeData previewExposeData5 = roomLIZ.exposeData;
                if (previewExposeData5 != null && (portraitData4 = previewExposeData5.getPortraitData()) != null && (pkPaid3 = portraitData4.getPkPaid()) != null && pkPaid3.longValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                long jLongValue3 = 3;
                if (z) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - LJIIJJI().getLong("PREVIEW_ACT_PK_DOT_SHOW_DAYS", 0L);
                    Long lLIZ = C924450a3U.LIZ().LIZ();
                    if (lLIZ != null) {
                        jLongValue2 = lLIZ.longValue();
                    } else {
                        jLongValue2 = 3;
                    }
                    if (jCurrentTimeMillis > jLongValue2 * 86400000) {
                        VHPreviewContext vHPreviewContextTc = this.LIZLLL.Tc();
                        this.LIZJ = ((InterfaceC1616790s4A) vHPreviewContextTc.V0.LIZ(vHPreviewContextTc, VHPreviewContext.H1[5])).onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 460), 170));
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PK 触发了频控  ");
                        Long lLIZ2 = C924450a3U.LIZ().LIZ();
                        if (lLIZ2 != null) {
                            jLongValue3 = lLIZ2.longValue();
                        }
                        Long.signum(jLongValue3);
                        long j = 60;
                        sb2.append(((((jLongValue3 * 86400000) - jCurrentTimeMillis) / 1000) / j) / j);
                        sb2.append(" 小时后解禁");
                        C1EWD.LIZJ(4, "LivePreviewActPK_", StringBuilderCache.release(sb2));
                        return;
                    }
                } else {
                    PreviewExposeData previewExposeData6 = roomLIZ.exposeData;
                    if (previewExposeData6 != null && (portraitData2 = previewExposeData6.getPortraitData()) != null && (exhibitionPaid3 = portraitData2.getExhibitionPaid()) != null && exhibitionPaid3.longValue() == 1) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - LJIIJJI().getLong("PREVIEW_ACT_EXHIBITION_DOT_SHOW_DAYS", 0L);
                        Long lLIZ3 = C924440a3T.LIZ().LIZ();
                        if (lLIZ3 != null) {
                            jLongValue = lLIZ3.longValue();
                        } else {
                            jLongValue = 3;
                        }
                        if (jCurrentTimeMillis2 <= jLongValue * 86400000) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("EXHIBITION 触发了频控  ");
                            Long lLIZ4 = C924440a3T.LIZ().LIZ();
                            if (lLIZ4 != null) {
                                jLongValue3 = lLIZ4.longValue();
                            }
                            Long.signum(jLongValue3);
                            long j2 = 60;
                            sb3.append(((((jLongValue3 * 86400000) - jCurrentTimeMillis2) / 1000) / j2) / j2);
                            sb3.append(" 小时后解禁");
                            C1EWD.LIZJ(4, "LivePreviewActPK_", StringBuilderCache.release(sb3));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                Disposable disposable = this.LJFF;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.LJFF = null;
                PreviewExposeData previewExposeData7 = roomLIZ.exposeData;
                if (previewExposeData7 != null && (portraitData3 = previewExposeData7.getPortraitData()) != null && (pkPaid2 = portraitData3.getPkPaid()) != null && pkPaid2.longValue() == 1) {
                    jLJII = C924450a3U.LIZ().LJII();
                } else {
                    jLJII = C924440a3T.LIZ().LJII();
                }
                this.LJFF = Observable.timer(jLJII, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, roomLIZ, 98), 170), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(BuildConfig.VERSION_CODE), 170));
                return;
            }
            LJIIJ();
            return;
        }
        C1EWD.LIZJ(4, "LivePreviewActPK_", "画像数据不匹配");
    }

    public PreviewActivitiesPkController(PreviewActivitiesPkConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZLLL = config.LIZ;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(858));
    }

    @Override // X.InterfaceC924260a3B
    public final void LJ(PreviewPromotionSyncData newData) {
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        C920700ZxR c920700ZxR2;
        C924170a32 c924170a322;
        Intrinsics.checkNotNullParameter(newData, "newData");
        C922050Zzc c922050ZzcC3 = this.LIZLLL.C3();
        PreviewViewShowingStatus previewViewShowingStatus = null;
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC3) != null && (c924170a322 = c920700ZxR2.LJIL) != null) {
            previewViewShowingStatus = c924170a322.LJIIIIZZ;
        }
        if (previewViewShowingStatus != PreviewViewShowingStatus.NOT_SHOW) {
            return;
        }
        this.LJ = newData;
        C922050Zzc c922050ZzcC32 = this.LIZLLL.C3();
        if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC32) != null && (c924170a32 = c920700ZxR.LJIL) != null && c924170a32.LIZIZ) {
            this.LIZLLL.K4(this.LIZ, true);
        } else {
            this.LIZLLL.T1(this.LIZ);
        }
    }

    @Override // X.InterfaceC924260a3B
    public final void LJIIIIZZ(AbstractC924270a3C abstractC924270a3C) {
        PreviewViewShowingStatus previewViewShowingStatus;
        PreviewActivitiesConfigType previewActivitiesConfigTypeLIZLLL;
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        C922050Zzc c922050ZzcC3 = this.LIZLLL.C3();
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC3) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
            previewViewShowingStatus = c924170a32.LJIIIIZZ;
        } else {
            previewViewShowingStatus = null;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING && !this.LJII) {
            LJIIIZ();
        }
        GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0a3R
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C920700ZxR c920700ZxR2;
                C924170a32 c924170a322;
                C922050Zzc c922050ZzcC32 = this.a.LIZLLL.C3();
                if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC32) != null && (c924170a322 = c920700ZxR2.LJIL) != null) {
                    PreviewViewShowingStatus previewViewShowingStatus2 = PreviewViewShowingStatus.SHOWED;
                    Intrinsics.checkNotNullParameter(previewViewShowingStatus2, "<set-?>");
                    c924170a322.LJIIIIZZ = previewViewShowingStatus2;
                }
            }
        }, 1000L);
        if (abstractC924270a3C != null) {
            previewActivitiesConfigTypeLIZLLL = abstractC924270a3C.LIZLLL();
        } else {
            previewActivitiesConfigTypeLIZLLL = null;
        }
        if (previewActivitiesConfigTypeLIZLLL == PreviewActivitiesConfigType.PK) {
            this.LIZLLL.je(this.LIZ, true);
        }
        clear();
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJI = null;
    }
}
