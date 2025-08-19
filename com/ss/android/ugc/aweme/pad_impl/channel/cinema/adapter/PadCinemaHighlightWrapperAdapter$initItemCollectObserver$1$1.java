package com.ss.android.ugc.aweme.pad_impl.channel.cinema.adapter;

import X.C09JA;
import X.C09KK;
import X.C10CA;
import X.C10CD;
import X.C10CF;
import X.C10CI;
import X.C10CJ;
import X.C10CL;
import X.C10CN;
import X.C19244810Ap;
import X.C19244910Aq;
import X.InterfaceC2383809Fp;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.response.ChannelPageResponse;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.adapter.PadCinemaHighlightWrapperAdapter$initItemCollectObserver$1$1", f = "PadCinemaHighlightWrapperAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class PadCinemaHighlightWrapperAdapter$initItemCollectObserver$1$1 extends SuspendLambda implements Function2<C09JA, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C10CA this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadCinemaHighlightWrapperAdapter$initItemCollectObserver$1$1(C10CA c10ca, Continuation<? super PadCinemaHighlightWrapperAdapter$initItemCollectObserver$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c10ca;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PadCinemaHighlightWrapperAdapter$initItemCollectObserver$1$1 padCinemaHighlightWrapperAdapter$initItemCollectObserver$1$1 = new PadCinemaHighlightWrapperAdapter$initItemCollectObserver$1$1(this.this$0, continuation);
        padCinemaHighlightWrapperAdapter$initItemCollectObserver$1$1.L$0 = obj;
        return padCinemaHighlightWrapperAdapter$initItemCollectObserver$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C09JA c09ja, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c09ja, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        InterfaceC2383809Fp next;
        int size;
        Aweme awemeLIZ;
        String str2;
        Integer numValueOf;
        Long lValueOf;
        String str3;
        String str4;
        AlbumInfoStruct albumInfoStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        AlbumInfoStruct albumInfoStruct2;
        EpisodeInfoStructNew episodeInfoStructNew2;
        AlbumInfoStruct albumInfoStruct3;
        C09KK previewInfo;
        ArrayList<C19244910Aq> sectionList;
        String str5;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct4;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C09JA c09ja = (C09JA) this.L$0;
            C10CA c10ca = this.this$0;
            ArrayList<InterfaceC2383809Fp> arrayList = c10ca.f3886X;
            if (arrayList != null) {
                Iterator<InterfaceC2383809Fp> it = arrayList.iterator();
                while (true) {
                    str = null;
                    if (it.hasNext()) {
                        next = it.next();
                        InterfaceC2383809Fp interfaceC2383809Fp = next;
                        if (interfaceC2383809Fp instanceof C10CD) {
                            Aweme awemeLIZ2 = ((C10CD) interfaceC2383809Fp).getPreviewInfo().LIZ();
                            if (awemeLIZ2 != null && (lVideoBriefStruct = awemeLIZ2.lvideoBrief) != null && (albumInfoStruct4 = lVideoBriefStruct.albumInfo) != null) {
                                str5 = albumInfoStruct4.albumId;
                            } else {
                                str5 = null;
                            }
                            if (Intrinsics.areEqual(str5, c09ja.LIZ)) {
                                break;
                            }
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                InterfaceC2383809Fp interfaceC2383809Fp2 = next;
                if (interfaceC2383809Fp2 != null) {
                    if (!(interfaceC2383809Fp2 instanceof C10CD)) {
                        return Unit.INSTANCE;
                    }
                    int iIndexOf = arrayList.indexOf(interfaceC2383809Fp2);
                    ChannelPageResponse channelPageResponse = c10ca.A;
                    if (channelPageResponse != null && (sectionList = channelPageResponse.getSectionList()) != null) {
                        size = sectionList.size();
                    } else {
                        size = 0;
                    }
                    int i = size + iIndexOf;
                    C10CD c10cdLJIILJJIL = LVTServiceImpl.LJJI().LJIILJJIL((C10CD) interfaceC2383809Fp2, c09ja.LIZIZ);
                    if (c10cdLJIILJJIL instanceof InterfaceC2383809Fp) {
                        arrayList.set(iIndexOf, c10cdLJIILJJIL);
                    }
                    c10ca.notifyItemChanged(i, Boxing.boxBoolean(c09ja.LIZIZ));
                    C10CN c10cn = C10CN.LIZ;
                    if (c10cdLJIILJJIL != null && (previewInfo = c10cdLJIILJJIL.getPreviewInfo()) != null) {
                        awemeLIZ = previewInfo.LIZ();
                    } else {
                        awemeLIZ = null;
                    }
                    boolean z = c09ja.LIZIZ;
                    if (awemeLIZ != null) {
                        C10CJ c10cj = C10CN.LIZJ;
                        C10CJ c10cj2 = C10CN.LIZLLL;
                        String strLIZ = C10CL.LIZ(c10cj, c10cj2);
                        if (z) {
                            str2 = "favourite_video";
                        } else {
                            str2 = "cancel_favourite_video";
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", strLIZ);
                        eventMapBuilderNewBuilder.appendParam("sub_tab_type", C10CN.LJ);
                        eventMapBuilderNewBuilder.appendParam("entrance", "lvideo");
                        eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZ.getGroupIdForMob());
                        eventMapBuilderNewBuilder.appendParam("is_landscape_status", 0);
                        LVideoBriefStruct lVideoBriefStruct2 = awemeLIZ.lvideoBrief;
                        if (lVideoBriefStruct2 != null && (albumInfoStruct3 = lVideoBriefStruct2.albumInfo) != null) {
                            numValueOf = Integer.valueOf(albumInfoStruct3.groupSource);
                        } else {
                            numValueOf = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("group_source", numValueOf);
                        LVideoBriefStruct lVideoBriefStruct3 = awemeLIZ.lvideoBrief;
                        if (lVideoBriefStruct3 != null && (episodeInfoStructNew2 = lVideoBriefStruct3.episodeInfo) != null) {
                            lValueOf = Long.valueOf(episodeInfoStructNew2.episodeType);
                        } else {
                            lValueOf = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("episode_type", lValueOf);
                        LVideoBriefStruct lVideoBriefStruct4 = awemeLIZ.lvideoBrief;
                        if (lVideoBriefStruct4 != null && (albumInfoStruct2 = lVideoBriefStruct4.albumInfo) != null) {
                            str3 = albumInfoStruct2.albumId;
                        } else {
                            str3 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("album_id", str3);
                        LVideoBriefStruct lVideoBriefStruct5 = awemeLIZ.lvideoBrief;
                        if (lVideoBriefStruct5 != null && (episodeInfoStructNew = lVideoBriefStruct5.episodeInfo) != null) {
                            str4 = episodeInfoStructNew.episodeId;
                        } else {
                            str4 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("episode_id", str4);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadLVTMobFunctions", "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadLVTMobFunctions", "collectEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Z)V", "0");
                        String str6 = C10CN.LJ;
                        int value = PadChannelCardDataType.HIGH_LIGHT.getValue();
                        String groupIdForMob = awemeLIZ.getGroupIdForMob();
                        LVideoBriefStruct lVideoBriefStruct6 = awemeLIZ.lvideoBrief;
                        if (lVideoBriefStruct6 != null && (albumInfoStruct = lVideoBriefStruct6.albumInfo) != null) {
                            str = albumInfoStruct.title;
                        }
                        C10CF.LIZIZ(z, c10cj, c10cj2, str6, new C19244810Ap(new C10CI(groupIdForMob, 0, str, null, null, null), 0, value, null, null, null, 0, null));
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
