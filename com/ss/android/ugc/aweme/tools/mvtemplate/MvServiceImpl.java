package com.ss.android.ugc.aweme.tools.mvtemplate;

import X.BinderC756990Tfy;
import X.C0GU1;
import X.C0RK2;
import X.C1440650nU4;
import X.C1G59;
import X.C2249061Cth;
import X.C2268221DjV;
import X.C343401Ev;
import X.C432790GrK;
import X.C433190Gry;
import X.C434060GtN;
import X.C434090GtQ;
import X.C544300LGf;
import X.C708550Rk2;
import X.DialogInterfaceOnClickListenerC433830Gt0;
import X.InterfaceC432780GrJ;
import X.InterfaceC432810GrM;
import X.InterfaceC433860Gt3;
import X.InterfaceC765180TtB;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.port.internal.draft.ReshootHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvApi;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.OldMvDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.utils.NLETemplateKt;
import com.ss.android.ugc.aweme.tools.mvtemplate.action.CutSameEnterAlbumAction;
import com.ss.android.ugc.aweme.tools.mvtemplate.action.CutSameEnterAlbumActionForNLE;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameThemeUtils;
import com.ss.android.ugc.aweme.tools.mvtemplate.utils.MusicDetailSupportPixelTemplate;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MvServiceImpl implements InterfaceC432780GrJ {
    public final ShortVideoContext LIZ;
    public C0GU1 LIZIZ;
    public NewMvItem LIZJ;
    public final C432790GrK LIZLLL;

    @Override // X.InterfaceC432780GrJ
    public final C434090GtQ LJI() {
        return new C434090GtQ(this);
    }

    @Override // X.InterfaceC432780GrJ
    public final MvApi LIZ() {
        return (MvApi) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", MvApi.class, 1205, null);
    }

    @Override // X.InterfaceC432780GrJ
    public final void LIZIZ(Activity activity) {
        CutSameThemeUtils.LIZ.getClass();
        CutSameThemeUtils.LJ(activity);
    }

    public MvServiceImpl(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = shortVideoContext;
        this.LIZLLL = new C432790GrK();
    }

    public final C0GU1 LJIIIIZZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.LIZIZ == null) {
            this.LIZIZ = AVServiceImpl.LIZ().effectService().createMvEffectPlatform(activity.getApplication());
        }
        C0GU1 c0gu1 = this.LIZIZ;
        Intrinsics.checkNotNull(c0gu1);
        return c0gu1;
    }

    @Override // X.InterfaceC432780GrJ
    public final void LIZLLL(Context context, final InterfaceC433860Gt3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C434060GtN.LIZ(context, new InterfaceC433860Gt3() { // from class: X.0Gt2
            @Override // X.InterfaceC433860Gt3
            public final void LIZ() {
                listener.LIZ();
            }

            @Override // X.InterfaceC433860Gt3
            public final void LIZIZ() {
                listener.LIZIZ();
            }
        });
    }

    @Override // X.InterfaceC432780GrJ
    public final void LJ(Context context, User user) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        InterfaceC765180TtB applicationService = C2268221DjV.LIZ().getApplicationService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://user/profile/");
        sb.append(user.getUid());
        C1440650nU4 c1440650nU4 = new C1440650nU4(StringBuilderCache.release(sb));
        c1440650nU4.LIZLLL("sec_user_id", user.getSecUid());
        c1440650nU4.LIZLLL("enter_from", "prop_page");
        String strLJ = c1440650nU4.LJ();
        applicationService.getClass();
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIJJI(null, strLJ);
    }

    @Override // X.InterfaceC432780GrJ
    public final void LJFF(String eventName, final Map<String, String> map, final boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        CreativeMonitorExperiment.LJII(eventName, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.MvServiceImpl$mob$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
                }
                if (z) {
                    creativeMobEvent.appendParam("shoot_way", this.LIZ.getEditReportModel().getShootWay());
                    creativeMobEvent.appendParam("creation_id", this.LIZ.F);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C544300LGf.LIZIZ(this.LIZ.getEditReportModel().getTrackParams(), linkedHashMap);
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        String str = (String) entry2.getKey();
                        Object value = entry2.getValue();
                        if (value != null) {
                            if (value instanceof String) {
                                creativeMobEvent.appendParam(str, (String) value);
                            } else {
                                creativeMobEvent.appendParam(str, value);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJII(final Activity activity, final Bundle bundle, final MvThemeData mvThemeData, final Function1 function1, final boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZLLL.LIZIZ(LJIIIIZZ(activity), mvThemeData.a, activity, new InterfaceC432810GrM() { // from class: X.0Gt1
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect, int i, long j) {
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
                if (z) {
                    C03DF.LIZIZ(effect);
                }
            }

            @Override // X.InterfaceC432810GrM
            public final void LJIIIZ(Effect effect) {
                C433890Gt6.LIZ(activity, mvThemeData, this.LIZ, bundle);
                String unzipPath = null;
                C433880Gt5.LIZ(mvThemeData, null, true);
                C433190Gry c433190Gry = C433190Gry.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MVRes: Download Success:");
                if (effect != null) {
                    unzipPath = effect.getUnzipPath();
                }
                sb.append(unzipPath);
                C1G59.LIZJ(c433190Gry, StringBuilderCache.release(sb));
                if (z) {
                    C03DF.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, effect, true);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                Effect effect2 = effect;
                C433890Gt6.LIZ(activity, mvThemeData, this.LIZ, bundle);
                String unzipPath = null;
                C433880Gt5.LIZ(mvThemeData, null, true);
                C433190Gry c433190Gry = C433190Gry.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MVRes: Download Success:");
                if (effect2 != null) {
                    unzipPath = effect2.getUnzipPath();
                }
                sb.append(unzipPath);
                C1G59.LIZJ(c433190Gry, StringBuilderCache.release(sb));
                if (z) {
                    C03DF.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, effect2, false);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String str = mvThemeData.y;
                Intrinsics.checkNotNullExpressionValue(str, "getMvId(...)");
                TemplateMonitor.LIZ.LJIIIIZZ(str, jCurrentTimeMillis2, true, 0, "");
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Activity activity2 = activity;
                CreativeStyleToastFactory.LIZJ(activity2, activity2.getResources().getString(R.string.__res_0x7f11777f));
                function1.invoke(Boolean.TRUE);
                C433880Gt5.LIZ(mvThemeData, e, false);
                if (effect != null) {
                    C433190Gry c433190Gry = C433190Gry.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MVRes: Download Failed: ");
                    sb.append(effect.getName());
                    sb.append(", e:");
                    sb.append(e);
                    C1G59.LJI(c433190Gry, StringBuilderCache.release(sb));
                } else {
                    C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MVRes: Download Failed: ");
                    sb2.append(mvThemeData.LJ());
                    sb2.append(",e:");
                    sb2.append(e);
                    C1G59.LJI(c433190Gry2, StringBuilderCache.release(sb2));
                }
                if (z) {
                    C03DF.LIZ(effect, System.currentTimeMillis() - jCurrentTimeMillis);
                }
                TemplateMonitor templateMonitor = TemplateMonitor.LIZ;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String str = mvThemeData.y;
                Intrinsics.checkNotNullExpressionValue(str, "getMvId(...)");
                templateMonitor.LJIIIIZZ(str, jCurrentTimeMillis2, false, Integer.valueOf(e.getErrorCode()), e.getMsg());
            }
        });
    }

    @Override // X.InterfaceC432780GrJ
    public final void LIZJ(final Activity activity, final NewMvItem item, final Function1<? super Boolean, Unit> allowGoSelectMedia, String mvEntrance, final Bundle extra) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(allowGoSelectMedia, "allowGoSelectMedia");
        Intrinsics.checkNotNullParameter(mvEntrance, "mvEntrance");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZJ = item;
        ShortVideoContext shortVideoContext = this.LIZ;
        shortVideoContext.e6 = mvEntrance;
        boolean zLIZ = C343401Ev.LIZ(shortVideoContext.X4);
        if (item.getType() == 0) {
            OldMvDataItem oldMvDataItem = item.getOldMvDataItem();
            if (oldMvDataItem != null) {
                MvThemeData mvThemeData = new MvThemeData();
                mvThemeData.y = String.valueOf(item.getId());
                mvThemeData.LJFF(oldMvDataItem.getEffect());
                mvThemeData.b = oldMvDataItem.getUrlPrefixList();
                mvThemeData.x = item.getChallengeIds();
                mvThemeData.z = oldMvDataItem.getEffect().getEffectId();
                mvThemeData.A = item.isImuseData();
                boolean zLJ = C708550Rk2.LJ(mvThemeData);
                if (zLJ) {
                    C708550Rk2.LJFF(activity, mvThemeData, new DialogInterfaceOnClickListenerC433830Gt0(this, activity, mvThemeData, zLIZ, allowGoSelectMedia, extra), new DialogInterface.OnCancelListener() { // from class: X.05y6
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            allowGoSelectMedia.invoke(Boolean.TRUE);
                        }
                    });
                    if (!(!zLJ)) {
                        return;
                    }
                }
                LJII(activity, extra, mvThemeData, allowGoSelectMedia, zLIZ);
                return;
            }
            return;
        }
        if (item.getType() != 1 && item.getType() != 4 && item.getType() != 2 && item.getType() != 5) {
            if (item.getType() == 14 && ((Boolean) MusicDetailSupportPixelTemplate.LIZ.getValue()).booleanValue()) {
                String shootWay = this.LIZ.getEditReportModel().getShootWay();
                if (shootWay == null) {
                    shootWay = "single_song";
                }
                ReshootHelper.LIZ(activity, shootWay, String.valueOf(item.getId()), "music_detail", "mv_try", extra);
                return;
            }
            CreativeStyleToastFactory.LIZJ(activity, activity.getResources().getString(R.string.__res_0x7f1160ff));
            C433190Gry c433190Gry = C433190Gry.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mv type can not match! mvType = ");
            sb.append(item.getType());
            sb.append(", mv_id = ");
            sb.append(item.getId());
            C1G59.LJI(c433190Gry, StringBuilderCache.release(sb));
            return;
        }
        C434060GtN.LIZ(activity, new InterfaceC433860Gt3() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.MvServiceImpl$goSelectMedia$2
            @Override // X.InterfaceC433860Gt3
            public final void LIZ() {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1166c4, activity);
            }

            @Override // X.InterfaceC433860Gt3
            public final void LIZIZ() {
                Bundle bundle = new Bundle();
                NewMvItem newMvItem = item;
                Bundle bundle2 = extra;
                bundle.putStringArrayList("Key_challenge_id", newMvItem.getChallengeIds());
                bundle.putAll(bundle2);
                if (!NLETemplateKt.LIZ(item.getCutsameDataItem(), item.getId()) && !item.isImuseData()) {
                    CutSameThemeUtils cutSameThemeUtils = CutSameThemeUtils.LIZ;
                    Activity activity2 = activity;
                    NewMvItem newMvItem2 = item;
                    ShortVideoContext shortVideoContext2 = this.LIZ;
                    MvServiceImpl mvServiceImpl = this;
                    BinderC756990Tfy binderC756990Tfy = new BinderC756990Tfy(mvServiceImpl.LIZJ, mvServiceImpl.LIZ);
                    final Function1<Boolean, Unit> function1 = allowGoSelectMedia;
                    Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.MvServiceImpl$goSelectMedia$2$onAllow$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            function1.invoke(Boolean.valueOf(!bool.booleanValue()));
                            return Unit.INSTANCE;
                        }
                    };
                    cutSameThemeUtils.getClass();
                    C0RK2 c0rk2 = C0RK2.LIZ;
                    CutSameEnterAlbumAction cutSameEnterAlbumAction = new CutSameEnterAlbumAction(activity2, newMvItem2, shortVideoContext2, bundle, binderC756990Tfy, function12);
                    c0rk2.getClass();
                    cutSameEnterAlbumAction.LIZ();
                    return;
                }
                CutSameThemeUtils cutSameThemeUtils2 = CutSameThemeUtils.LIZ;
                Activity activity3 = activity;
                NewMvItem newMvItem3 = item;
                ShortVideoContext shortVideoContext3 = this.LIZ;
                MvServiceImpl mvServiceImpl2 = this;
                BinderC756990Tfy binderC756990Tfy2 = new BinderC756990Tfy(mvServiceImpl2.LIZJ, mvServiceImpl2.LIZ);
                final Function1<Boolean, Unit> function13 = allowGoSelectMedia;
                Function1<Boolean, Unit> function14 = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.MvServiceImpl$goSelectMedia$2$onAllow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        function13.invoke(Boolean.valueOf(!bool.booleanValue()));
                        return Unit.INSTANCE;
                    }
                };
                cutSameThemeUtils2.getClass();
                C0RK2 c0rk22 = C0RK2.LIZ;
                CutSameEnterAlbumActionForNLE cutSameEnterAlbumActionForNLE = new CutSameEnterAlbumActionForNLE(activity3, newMvItem3, shortVideoContext3, bundle, binderC756990Tfy2, function14);
                c0rk22.getClass();
                cutSameEnterAlbumActionForNLE.LIZ();
            }
        });
    }
}
