package com.ss.android.ugc.aweme.lvideo.theater;

import X.C09JA;
import X.C09L7;
import X.C09LB;
import X.C1450405fH;
import X.InterfaceC2383809Fp;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.TheaterGuide;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockStyle;
import com.ss.android.ugc.aweme.lvideo.theater.model.PreviewLVideo;
import com.ss.android.ugc.aweme.ml.video.ab.LVideoRevisitGuideExp;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2$observeCollectEvent$1", f = "LVTheaterPageFragmentV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTheaterPageFragmentV2$observeCollectEvent$1 extends SuspendLambda implements Function2<C09JA, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LVTheaterPageFragmentV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTheaterPageFragmentV2$observeCollectEvent$1(LVTheaterPageFragmentV2 lVTheaterPageFragmentV2, Continuation<? super LVTheaterPageFragmentV2$observeCollectEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = lVTheaterPageFragmentV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LVTheaterPageFragmentV2$observeCollectEvent$1 lVTheaterPageFragmentV2$observeCollectEvent$1 = new LVTheaterPageFragmentV2$observeCollectEvent$1(this.this$0, continuation);
        lVTheaterPageFragmentV2$observeCollectEvent$1.L$0 = obj;
        return lVTheaterPageFragmentV2$observeCollectEvent$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C09JA c09ja, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c09ja, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object next;
        Bundle arguments;
        List<BlockItem> items;
        BlockItem blockItem;
        TheaterGuide theaterGuide;
        String str2;
        Integer numValueOf;
        Long lValueOf;
        String str3;
        EpisodeInfoStructNew episodeInfoStructNew;
        AlbumInfoStruct albumInfoStruct;
        EpisodeInfoStructNew episodeInfoStructNew2;
        AlbumInfoStruct albumInfoStruct2;
        String str4;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C09JA c09ja = (C09JA) this.L$0;
            Collection collection = this.this$0.wV().mItems;
            Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : collection) {
                if (obj2 instanceof PreviewLVideo) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                str = null;
                if (it.hasNext()) {
                    next = it.next();
                    Aweme awemeLIZ = ((PreviewLVideo) next).getPreviewInfo().LIZ();
                    if (awemeLIZ != null && (lVideoBriefStruct = awemeLIZ.lvideoBrief) != null && (albumInfoStruct3 = lVideoBriefStruct.albumInfo) != null) {
                        str4 = albumInfoStruct3.albumId;
                    } else {
                        str4 = null;
                    }
                    if (Intrinsics.areEqual(str4, c09ja.LIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            PreviewLVideo previewLVideo = (PreviewLVideo) next;
            if (previewLVideo != null) {
                LVTheaterPageFragmentV2 lVTheaterPageFragmentV2 = this.this$0;
                int iIndexOf = lVTheaterPageFragmentV2.wV().mItems.indexOf(previewLVideo);
                PreviewLVideo previewLVideoCopy = previewLVideo.copy(previewLVideo.previewInfo, previewLVideo.logPbBean, c09ja.LIZIZ);
                lVTheaterPageFragmentV2.wV().mItems.set(iIndexOf, previewLVideoCopy);
                lVTheaterPageFragmentV2.wV().notifyItemChanged(iIndexOf, Boxing.boxBoolean(c09ja.LIZIZ));
                Aweme awemeLIZ2 = previewLVideoCopy.getPreviewInfo().LIZ();
                boolean z = c09ja.LIZIZ;
                if (awemeLIZ2 != null) {
                    if (z) {
                        str2 = "favourite_video";
                    } else {
                        str2 = "cancel_favourite_video";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "lvideo_page");
                    eventMapBuilderNewBuilder.appendParam("entrance", "lvideo");
                    eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZ2.getGroupIdForMob());
                    eventMapBuilderNewBuilder.appendParam("is_landscape_status", 0);
                    LVideoBriefStruct lVideoBriefStruct2 = awemeLIZ2.lvideoBrief;
                    if (lVideoBriefStruct2 != null && (albumInfoStruct2 = lVideoBriefStruct2.albumInfo) != null) {
                        numValueOf = Integer.valueOf(albumInfoStruct2.groupSource);
                    } else {
                        numValueOf = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("group_source", numValueOf);
                    LVideoBriefStruct lVideoBriefStruct3 = awemeLIZ2.lvideoBrief;
                    if (lVideoBriefStruct3 != null && (episodeInfoStructNew2 = lVideoBriefStruct3.episodeInfo) != null) {
                        lValueOf = Long.valueOf(episodeInfoStructNew2.episodeType);
                    } else {
                        lValueOf = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("episode_type", lValueOf);
                    LVideoBriefStruct lVideoBriefStruct4 = awemeLIZ2.lvideoBrief;
                    if (lVideoBriefStruct4 != null && (albumInfoStruct = lVideoBriefStruct4.albumInfo) != null) {
                        str3 = albumInfoStruct.albumId;
                    } else {
                        str3 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("album_id", str3);
                    LVideoBriefStruct lVideoBriefStruct5 = awemeLIZ2.lvideoBrief;
                    if (lVideoBriefStruct5 != null && (episodeInfoStructNew = lVideoBriefStruct5.episodeInfo) != null) {
                        str = episodeInfoStructNew.episodeId;
                    }
                    eventMapBuilderNewBuilder.appendParam("episode_id", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.collect.EventsKt", "com.ss.android.ugc.aweme.lvideo.theater.collect.EventsKt", "collectEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Z)V", ProfileManager.VERSION);
                }
            }
            Collection<InterfaceC2383809Fp> collection2 = this.this$0.wV().mItems;
            Intrinsics.checkNotNullExpressionValue(collection2, "getData(...)");
            LVTheaterPageFragmentV2 lVTheaterPageFragmentV22 = this.this$0;
            for (InterfaceC2383809Fp interfaceC2383809Fp : collection2) {
                if (interfaceC2383809Fp instanceof BlockBeanInfo) {
                    BlockBeanInfo blockBeanInfo = (BlockBeanInfo) interfaceC2383809Fp;
                    if (blockBeanInfo.getBlockStyle() == BlockStyle.GuideEntrance.getValue() && !lVTheaterPageFragmentV22.zV() && ((arguments = lVTheaterPageFragmentV22.getArguments()) == null || arguments.getString("token") == null)) {
                        if (!((Boolean) LVideoRevisitGuideExp.LIZ.getValue()).booleanValue() && (items = blockBeanInfo.getItems()) != null && (blockItem = (BlockItem) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null && (theaterGuide = blockItem.getTheaterGuide()) != null && theaterGuide.getNeedGuideAdd() && !lVTheaterPageFragmentV22.B) {
                            lVTheaterPageFragmentV22.B = true;
                            Boolean value = ((C09LB) lVTheaterPageFragmentV22.g.getValue()).b.getValue();
                            Boolean bool = Boolean.TRUE;
                            if (!Intrinsics.areEqual(value, bool) && lVTheaterPageFragmentV22.uV()) {
                                C09L7 c09l7 = C09L7.LIZ;
                                FragmentActivity fragmentActivityRequireActivity = lVTheaterPageFragmentV22.requireActivity();
                                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                                boolean hitNewVersion = blockItem.getTheaterGuide().getHitNewVersion();
                                String str5 = lVTheaterPageFragmentV22.xV().g;
                                String str6 = "";
                                if (str5 == null) {
                                    str5 = "";
                                }
                                String str7 = lVTheaterPageFragmentV22.xV().h;
                                if (str7 != null) {
                                    str6 = str7;
                                }
                                c09l7.getClass();
                                C09L7.LIZJ(fragmentActivityRequireActivity, str6, hitNewVersion, str5);
                                ((C09LB) lVTheaterPageFragmentV22.g.getValue()).a.postValue(bool);
                                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder2.appendParam("enter_from", "lvideo_page");
                                eventMapBuilderNewBuilder2.appendParam("add_method", "collect");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_add_homepage_success", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "logGuideAddEntranceSucc", "(Ljava/lang/String;)V", "0");
                                FragmentActivity fragmentActivityRequireActivity2 = lVTheaterPageFragmentV22.requireActivity();
                                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                                C1450405fH.LIZ(fragmentActivityRequireActivity2, blockItem.getTheaterGuide());
                            }
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
