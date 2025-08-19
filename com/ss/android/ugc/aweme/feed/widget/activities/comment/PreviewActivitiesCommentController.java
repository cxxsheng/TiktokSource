package com.ss.android.ugc.aweme.feed.widget.activities.comment;

import X.AbstractC915910Zpi;
import X.AbstractC924270a3C;
import X.C0BH7;
import X.C0UMB;
import X.C197301121g;
import X.C1EWD;
import X.C916540Zqj;
import X.C920700ZxR;
import X.C922050Zzc;
import X.C924170a32;
import X.C924300a3F;
import X.C924310a3G;
import X.C924320a3H;
import X.InterfaceC921980ZzV;
import X.InterfaceC924260a3B;
import X.InterfaceC924290a3E;
import Y.AComparatorS75S0000000_22;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.activities.PreviewViewShowingStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.activities.PreviewActivitiesConfigType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.activities.comment.PreviewActivitiesCommentController;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class PreviewActivitiesCommentController implements InterfaceC924260a3B {
    public final PreviewActivitiesCommentConfig LIZ;
    public final InterfaceC924290a3E LIZIZ;
    public PreviewPromotionSyncData LIZJ;
    public Disposable LIZLLL;
    public Disposable LJ;
    public final ArrayList<AbstractC915910Zpi> LJFF;
    public long LJI;

    @Override // X.InterfaceC924260a3B
    public final void LIZ() {
    }

    @Override // X.InterfaceC924260a3B
    public final void LJI() {
    }

    @Override // X.InterfaceC924260a3B
    public final boolean LJII() {
        return false;
    }

    @Override // X.InterfaceC924260a3B
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC924260a3B
    public final void onBind() {
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZIZ() {
        clear();
    }

    public final AbstractC915910Zpi LJIILIIL() {
        C920700ZxR c920700ZxR;
        C922050Zzc c922050ZzcC3 = this.LIZ.LIZ.C3();
        if (!(c922050ZzcC3 instanceof C920700ZxR) || (c920700ZxR = (C920700ZxR) c922050ZzcC3) == null) {
            return null;
        }
        return c920700ZxR.LJJII;
    }

    @Override // X.InterfaceC924260a3B
    public final void clear() {
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = null;
        Disposable disposable2 = this.LJ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LJ = null;
    }

    @Override // X.InterfaceC924260a3B
    public final void unBind() {
        clear();
        this.LIZIZ.je(this.LIZ, false);
        LJIIJ();
        this.LIZJ = null;
        this.LJFF.clear();
        this.LJI = 0L;
    }

    public final void LJIIJ() {
        C920700ZxR c920700ZxR;
        C920700ZxR c920700ZxR2;
        C922050Zzc c922050ZzcC3 = this.LIZ.LIZ.C3();
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC3) != null) {
            c920700ZxR2.LJJII = null;
        }
        C922050Zzc c922050ZzcC32 = this.LIZ.LIZ.C3();
        if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC32) != null) {
            c920700ZxR.LJJIII = null;
        }
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZJ() {
        PreviewViewShowingStatus previewViewShowingStatus;
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        C922050Zzc c922050ZzcC3 = this.LIZIZ.C3();
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC3) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
            previewViewShowingStatus = c924170a32.LJII;
        } else {
            previewViewShowingStatus = null;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
            LJIIJJI();
            return;
        }
        if (previewViewShowingStatus != PreviewViewShowingStatus.NOT_SHOW) {
            return;
        }
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJ = null;
        this.LJ = Observable.timer(C924300a3F.LIZ().LJFF(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS906S0100000_22(this, 452), 139), new AConsumerS106S0100000_19((Function1) AFLambdaS380S0000000_22.get$arr$(187), 139));
    }

    @Override // X.InterfaceC924260a3B
    public final void LIZLLL() {
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        C920700ZxR c920700ZxR2;
        C924170a32 c924170a322;
        clear();
        this.LIZIZ.je(this.LIZ, true);
        C0BH7 c0bh7LJ = this.LIZ.LJ();
        if (c0bh7LJ != null) {
            TimonTransmit.android_view_View_postDelayed(c0bh7LJ, new Runnable() { // from class: X.0a3J
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIJ();
                }
            }, 300L);
        }
        C922050Zzc c922050ZzcC3 = this.LIZIZ.C3();
        PreviewViewShowingStatus previewViewShowingStatus = null;
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC3) != null && (c924170a322 = c920700ZxR2.LJIL) != null) {
            previewViewShowingStatus = c924170a322.LJII;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
            LJIILJJIL();
            C922050Zzc c922050ZzcC32 = this.LIZIZ.C3();
            if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC32) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
                PreviewViewShowingStatus previewViewShowingStatus2 = PreviewViewShowingStatus.SHOWED;
                Intrinsics.checkNotNullParameter(previewViewShowingStatus2, "<set-?>");
                c924170a32.LJII = previewViewShowingStatus2;
            }
        }
    }

    @Override // X.InterfaceC924260a3B
    public final void LJFF() {
        LinkedList<AbstractC915910Zpi> hotCommentList;
        AbstractC915910Zpi abstractC915910Zpi;
        this.LIZIZ.Tc().q.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0ZxY
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "PreviewActivitiesCommentController";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                PreviewViewShowingStatus previewViewShowingStatus;
                String string;
                String string2;
                C920700ZxR c920700ZxR;
                C924170a32 c924170a32;
                Intrinsics.checkNotNullParameter(params, "params");
                List<String> list = C909400ZfD.LIZ;
                Bundle bundle = new Bundle();
                PreviewActivitiesCommentController previewActivitiesCommentController = this.LIZ;
                C922050Zzc c922050ZzcC3 = previewActivitiesCommentController.LIZIZ.C3();
                String featuredChat = null;
                if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC3) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
                    previewViewShowingStatus = c924170a32.LJII;
                } else {
                    previewViewShowingStatus = null;
                }
                if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
                    bundle.putString("guide_type", "selected_comment");
                    AbstractC915910Zpi abstractC915910Zpi2 = (AbstractC915910Zpi) CollectionsKt___CollectionsKt.lastOrNull((List) previewActivitiesCommentController.LJFF);
                    if (abstractC915910Zpi2 != null) {
                        string = Integer.valueOf(abstractC915910Zpi2.getType()).toString();
                    } else {
                        string = null;
                    }
                    bundle.putString("explicit_comment_type", string);
                    if (abstractC915910Zpi2 != null && abstractC915910Zpi2.getType() == 2) {
                        Long msgId = abstractC915910Zpi2.getMsgId();
                        if (msgId != null) {
                            string2 = msgId.toString();
                        } else {
                            string2 = null;
                        }
                        bundle.putString("interaction_theme_id", string2);
                        if (abstractC915910Zpi2 != null) {
                            featuredChat = abstractC915910Zpi2.getFeaturedChat();
                        }
                        bundle.putString("interaction_theme_text", featuredChat);
                    }
                    bundle.putString("is_explicit_comment", ProfileManager.VERSION);
                } else {
                    bundle.putString("is_explicit_comment", "0");
                }
                C909400ZfD.LIZ(params, bundle);
            }
        });
        this.LJI = System.currentTimeMillis();
        PreviewPromotionSyncData previewPromotionSyncData = this.LIZJ;
        if (previewPromotionSyncData != null && (hotCommentList = previewPromotionSyncData.getHotCommentList()) != null && (abstractC915910Zpi = (AbstractC915910Zpi) CollectionsKt___CollectionsKt.firstOrNull((List) hotCommentList)) != null) {
            int i = BottomGuideWidget.B;
            C916540Zqj.LIZJ(this.LIZIZ.getAweme(), this.LIZIZ.Tc(), 1, MapsKt__MapsKt.hashMapOf(TuplesKt.to("guide_type", "selected_comment"), TuplesKt.to("explicit_comment_type", String.valueOf(abstractC915910Zpi.getType())), TuplesKt.to("is_explicit_comment", ProfileManager.VERSION)));
            LJIIL(abstractC915910Zpi);
        }
        C0BH7 c0bh7LJ = this.LIZ.LJ();
        if (c0bh7LJ != null) {
            c0bh7LJ.LIZ(this.LIZJ);
        }
        LJIIJJI();
    }

    public final void LJIIJJI() {
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        clear();
        C922050Zzc c922050ZzcC3 = this.LIZIZ.C3();
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC3) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
            PreviewViewShowingStatus previewViewShowingStatus = PreviewViewShowingStatus.SHOWING;
            Intrinsics.checkNotNullParameter(previewViewShowingStatus, "<set-?>");
            c924170a32.LJII = previewViewShowingStatus;
        }
        this.LIZLLL = Observable.interval(C924300a3F.LIZ().LJ(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS906S0100000_22(this, 449), 139));
    }

    public final void LJIILJJIL() {
        PreviewViewShowingStatus previewViewShowingStatus;
        Room room;
        String ownerUserIdString;
        Long lValueOf;
        Object requestId;
        Integer numValueOf;
        IRoom liveRoom;
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        C922050Zzc c922050ZzcC3 = this.LIZIZ.C3();
        String featuredChat = null;
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC3) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
            previewViewShowingStatus = c924170a32.LJII;
        } else {
            previewViewShowingStatus = null;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
            long jCurrentTimeMillis = 0;
            if (this.LJI != 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - this.LJI;
            }
            Aweme aweme = this.LIZIZ.getAweme();
            if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
                room = AwemeUtilsKt.toRoom(liveRoom);
            } else {
                room = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (room != null) {
                ownerUserIdString = room.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", ownerUserIdString);
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            } else {
                lValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", this.LIZIZ.Tc().j);
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            Aweme aweme2 = this.LIZIZ.getAweme();
            if (aweme2 == null || (requestId = aweme2.getRequestId()) == null) {
                requestId = 0;
            }
            eventMapBuilderNewBuilder.appendParam("request_id", requestId);
            ArrayList<AbstractC915910Zpi> arrayList = this.LJFF;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<AbstractC915910Zpi> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next().getMsgId());
            }
            eventMapBuilderNewBuilder.appendParam("comment_id_list", arrayList2);
            AbstractC915910Zpi abstractC915910Zpi = (AbstractC915910Zpi) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJFF);
            if (abstractC915910Zpi != null) {
                numValueOf = Integer.valueOf(abstractC915910Zpi.getType());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("explicit_comment_type", numValueOf);
            AbstractC915910Zpi abstractC915910Zpi2 = (AbstractC915910Zpi) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJFF);
            if (abstractC915910Zpi2 != null && abstractC915910Zpi2.getType() == 2) {
                eventMapBuilderNewBuilder.appendParam("interaction_theme_id", abstractC915910Zpi2.getMsgId());
                if (abstractC915910Zpi2 != null) {
                    featuredChat = abstractC915910Zpi2.getFeaturedChat();
                }
                eventMapBuilderNewBuilder.appendParam("interaction_theme_text", featuredChat);
            }
            eventMapBuilderNewBuilder.appendParam("comment_num", this.LJFF.size());
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_explicit_comment_finish_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.activities.comment.PreviewActivitiesCommentController", "com.ss.android.ugc.aweme.feed.widget.activities.comment.PreviewActivitiesCommentController", "mobFinish", "()V", "0");
        }
    }

    public final void LJIILL() {
        LinkedList<AbstractC915910Zpi> hotCommentList;
        LinkedList<AbstractC915910Zpi> hotCommentList2;
        int i;
        int i2;
        int i3;
        PreviewPromotionSyncData previewPromotionSyncData = this.LIZJ;
        if (previewPromotionSyncData != null && (hotCommentList = previewPromotionSyncData.getHotCommentList()) != null) {
            if (hotCommentList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(hotCommentList, new AComparatorS75S0000000_22(2));
            }
            C924310a3G c924310a3GLIZ = C924320a3H.LIZ();
            PreviewPromotionSyncData previewPromotionSyncData2 = this.LIZJ;
            if (previewPromotionSyncData2 != null) {
                hotCommentList2 = previewPromotionSyncData2.getHotCommentList();
            } else {
                hotCommentList2 = null;
            }
            int iLJFF = c924310a3GLIZ.LJFF();
            int iLIZLLL = c924310a3GLIZ.LIZLLL();
            int iLIZJ = c924310a3GLIZ.LIZJ();
            if (hotCommentList2 != null) {
                int i4 = 0;
                if (hotCommentList2.isEmpty()) {
                    i = 0;
                } else {
                    Iterator<AbstractC915910Zpi> it = hotCommentList2.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (it.next().getType() == 2 && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                if (i <= iLJFF) {
                    if (hotCommentList2.isEmpty()) {
                        i2 = 0;
                    } else {
                        Iterator<AbstractC915910Zpi> it2 = hotCommentList2.iterator();
                        i2 = 0;
                        while (it2.hasNext()) {
                            if (it2.next().getType() == 1 && (i2 = i2 + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    if (i2 <= iLIZLLL) {
                        if (hotCommentList2.isEmpty()) {
                            i3 = 0;
                        } else {
                            Iterator<AbstractC915910Zpi> it3 = hotCommentList2.iterator();
                            i3 = 0;
                            while (it3.hasNext()) {
                                if (it3.next().getType() == 0 && (i3 = i3 + 1) < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        if (i3 <= iLIZJ) {
                            C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", "精选评论。trimSortedList  不需要裁剪");
                            return;
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                Iterator<AbstractC915910Zpi> it4 = hotCommentList2.iterator();
                Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                int i5 = 0;
                int i6 = 0;
                while (it4.hasNext()) {
                    AbstractC915910Zpi next = it4.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    AbstractC915910Zpi abstractC915910Zpi = next;
                    int type = abstractC915910Zpi.getType();
                    if (type != 0) {
                        if (type != 1) {
                            if (type == 2 && i4 < iLJFF) {
                                arrayList.add(abstractC915910Zpi);
                                i4++;
                            }
                        } else if (i5 < iLIZLLL) {
                            arrayList.add(abstractC915910Zpi);
                            i5++;
                        }
                    } else if (i6 < iLIZJ) {
                        arrayList.add(abstractC915910Zpi);
                        i6++;
                    }
                }
                hotCommentList2.clear();
                hotCommentList2.addAll(arrayList);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("精选评论裁剪后: A=");
                sb.append(i4);
                sb.append(" B=");
                sb.append(i5);
                sb.append(" C=");
                sb.append(i6);
                C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", StringBuilderCache.release(sb));
            }
        }
    }

    public PreviewActivitiesCommentController(PreviewActivitiesCommentConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = config.LIZ;
        this.LJFF = new ArrayList<>();
    }

    public static boolean LJIIIZ(AbstractC915910Zpi abstractC915910Zpi) {
        int iLJ;
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (abstractC915910Zpi.getType() != 1 && abstractC915910Zpi.getType() != 2) {
            Integer numLIZJ = C924300a3F.LIZ().LIZJ();
            if (numLIZJ != null) {
                iLJ = numLIZJ.intValue();
            } else {
                iLJ = 360;
            }
        } else {
            iLJ = C924320a3H.LIZ().LJ();
        }
        long j = jCurrentTimeMillis / 1000;
        Long eventTime = abstractC915910Zpi.getEventTime();
        if (eventTime != null) {
            jLongValue = eventTime.longValue();
        } else {
            jLongValue = 0;
        }
        if (j - jLongValue > iLJ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC924260a3B
    public final void LJIIIIZZ(AbstractC924270a3C abstractC924270a3C) {
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        C920700ZxR c920700ZxR2;
        C924170a32 c924170a322;
        C922050Zzc c922050ZzcC3 = this.LIZIZ.C3();
        PreviewViewShowingStatus previewViewShowingStatus = null;
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC3) != null && (c924170a322 = c920700ZxR2.LJIL) != null) {
            previewViewShowingStatus = c924170a322.LJII;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
            LJIILJJIL();
            C922050Zzc c922050ZzcC32 = this.LIZIZ.C3();
            if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC32) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
                PreviewViewShowingStatus previewViewShowingStatus2 = PreviewViewShowingStatus.SHOWED;
                Intrinsics.checkNotNullParameter(previewViewShowingStatus2, "<set-?>");
                c924170a32.LJII = previewViewShowingStatus2;
            }
        }
        this.LIZIZ.je(this.LIZ, true);
        C0BH7 c0bh7LJ = this.LIZ.LJ();
        if (c0bh7LJ != null) {
            TimonTransmit.android_view_View_postDelayed(c0bh7LJ, new Runnable() { // from class: X.0a3I
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIJ();
                }
            }, 300L);
        }
    }

    public final void LJIIL(AbstractC915910Zpi abstractC915910Zpi) {
        Room room;
        String ownerUserIdString;
        Long lValueOf;
        Object requestId;
        Long msgId;
        IRoom liveRoom;
        C920700ZxR c920700ZxR;
        C920700ZxR c920700ZxR2;
        this.LJFF.add(abstractC915910Zpi);
        C922050Zzc c922050ZzcC3 = this.LIZ.LIZ.C3();
        String featuredChat = null;
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC3) != null) {
            c920700ZxR2.LJJIII = abstractC915910Zpi;
        }
        if (abstractC915910Zpi.getType() == 2) {
            C922050Zzc c922050ZzcC32 = this.LIZ.LIZ.C3();
            if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC32) != null) {
                c920700ZxR.LJJII = abstractC915910Zpi;
            }
            if (LJIILIIL() != null) {
                Aweme aweme = this.LIZIZ.getAweme();
                if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
                    room = AwemeUtilsKt.toRoom(liveRoom);
                } else {
                    room = null;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (room != null) {
                    ownerUserIdString = room.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                eventMapBuilderNewBuilder.appendParam("anchor_id", ownerUserIdString);
                if (room != null) {
                    lValueOf = Long.valueOf(room.getId());
                } else {
                    lValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
                eventMapBuilderNewBuilder.appendParam("enter_from_merge", this.LIZIZ.Tc().j);
                eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
                eventMapBuilderNewBuilder.appendParam("action_type", "click");
                Aweme aweme2 = this.LIZIZ.getAweme();
                if (aweme2 == null || (requestId = aweme2.getRequestId()) == null) {
                    requestId = 0;
                }
                eventMapBuilderNewBuilder.appendParam("request_id", requestId);
                eventMapBuilderNewBuilder.appendParam("is_explicit_comment", 1);
                eventMapBuilderNewBuilder.appendParam("guide_type", "selected_comment");
                eventMapBuilderNewBuilder.appendParam("explicit_comment_type", 2);
                AbstractC915910Zpi abstractC915910ZpiLJIILIIL = LJIILIIL();
                if (abstractC915910ZpiLJIILIIL != null) {
                    msgId = abstractC915910ZpiLJIILIIL.getMsgId();
                } else {
                    msgId = null;
                }
                eventMapBuilderNewBuilder.appendParam("interaction_theme_id", msgId);
                AbstractC915910Zpi abstractC915910ZpiLJIILIIL2 = LJIILIIL();
                if (abstractC915910ZpiLJIILIIL2 != null) {
                    featuredChat = abstractC915910ZpiLJIILIIL2.getFeaturedChat();
                }
                eventMapBuilderNewBuilder.appendParam("interaction_theme_text", featuredChat);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_preview_guide_interaction_theme_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.activities.comment.PreviewActivitiesCommentController", "com.ss.android.ugc.aweme.feed.widget.activities.comment.PreviewActivitiesCommentController", "mobTopicShow", "()V", "0");
            }
        }
    }

    @Override // X.InterfaceC924260a3B
    public final synchronized void LJ(PreviewPromotionSyncData newData) {
        PreviewViewShowingStatus previewViewShowingStatus;
        boolean z;
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        PreviewViewShowingStatus previewViewShowingStatus2;
        LinkedList<AbstractC915910Zpi> hotCommentList;
        C920700ZxR c920700ZxR2;
        C924170a32 c924170a322;
        PreviewPromotionSyncData previewPromotionSyncData;
        LinkedList<AbstractC915910Zpi> hotCommentList2;
        LinkedList<AbstractC915910Zpi> hotCommentList3;
        C920700ZxR c920700ZxR3;
        C924170a32 c924170a323;
        Intrinsics.checkNotNullParameter(newData, "newData");
        C922050Zzc c922050ZzcC3 = this.LIZIZ.C3();
        PreviewActivitiesConfigType previewActivitiesConfigTypeLIZLLL = null;
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR3 = (C920700ZxR) c922050ZzcC3) != null && (c924170a323 = c920700ZxR3.LJIL) != null) {
            previewViewShowingStatus = c924170a323.LJII;
        } else {
            previewViewShowingStatus = null;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWED) {
            return;
        }
        if (this.LIZIZ.ya() != null) {
            AbstractC924270a3C abstractC924270a3CYa = this.LIZIZ.ya();
            if (abstractC924270a3CYa != null) {
                previewActivitiesConfigTypeLIZLLL = abstractC924270a3CYa.LIZLLL();
            }
            if (previewActivitiesConfigTypeLIZLLL != PreviewActivitiesConfigType.COMMENT) {
                return;
            }
        }
        LinkedList<AbstractC915910Zpi> hotCommentList4 = newData.getHotCommentList();
        if (hotCommentList4 != null) {
            C197301121g.LIZIZ(hotCommentList4, new ALambdaS906S0100000_22(this, 450));
        }
        LinkedList<AbstractC915910Zpi> hotCommentList5 = newData.getHotCommentList();
        if (hotCommentList5 != null && hotCommentList5.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", "评论  数据为空");
            LJIIJ();
            return;
        }
        PreviewPromotionSyncData previewPromotionSyncData2 = this.LIZJ;
        if (previewPromotionSyncData2 != null && (hotCommentList3 = previewPromotionSyncData2.getHotCommentList()) != null) {
            C197301121g.LIZIZ(hotCommentList3, new ALambdaS906S0100000_22(this, 451));
        }
        Integer type = newData.getType();
        if (type != null && type.intValue() == 6 && (previewPromotionSyncData = this.LIZJ) != null && (hotCommentList2 = previewPromotionSyncData.getHotCommentList()) != null) {
            C197301121g.LIZIZ(hotCommentList2, AFLambdaS380S0000000_22.get$arr$(186));
        }
        C922050Zzc c922050ZzcC32 = this.LIZIZ.C3();
        if ((c922050ZzcC32 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC32) != null && (c924170a32 = c920700ZxR.LJIL) != null && (previewViewShowingStatus2 = c924170a32.LJII) != null) {
            int i = C0UMB.LIZ[previewViewShowingStatus2.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.LIZJ = newData;
                    LJIILL();
                    C922050Zzc c922050ZzcC33 = this.LIZIZ.C3();
                    if ((c922050ZzcC33 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) c922050ZzcC33) != null && (c924170a322 = c920700ZxR2.LJIL) != null && c924170a322.LIZLLL) {
                        this.LIZIZ.K4(this.LIZ, false);
                    } else {
                        this.LIZIZ.T1(this.LIZ);
                    }
                }
            } else {
                PreviewPromotionSyncData previewPromotionSyncData3 = this.LIZJ;
                if (previewPromotionSyncData3 != null && (hotCommentList = previewPromotionSyncData3.getHotCommentList()) != null) {
                    Collection<? extends AbstractC915910Zpi> hotCommentList6 = newData.getHotCommentList();
                    if (hotCommentList6 == null) {
                        hotCommentList6 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    hotCommentList.addAll(hotCommentList6);
                }
                LJIILL();
                C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", "评论  续新数据");
            }
        }
    }
}
