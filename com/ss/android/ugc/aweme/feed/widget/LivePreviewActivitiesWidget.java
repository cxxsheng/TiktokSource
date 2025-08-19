package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC916820ZrB;
import X.AbstractC924270a3C;
import X.C0BH7;
import X.C197301121g;
import X.C1EWD;
import X.C916610Zqq;
import X.C920120ZwV;
import X.C922050Zzc;
import X.C924230a38;
import X.C924240a39;
import X.C924250a3A;
import X.C924320a3H;
import X.C925080a4V;
import X.InterfaceC916870ZrG;
import X.InterfaceC924260a3B;
import X.InterfaceC924290a3E;
import Y.ACListenerS59S0100000_22;
import Y.AComparatorS75S0000000_22;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.LiveActivitiesPriority;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewFeaturedChatSyncData;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewHotComment;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewTopicComment;
import com.bytedance.android.livesdkapi.depend.message.wrds.RoomCommentTopicMessage;
import com.bytedance.android.livesdkapi.depend.message.wrds.WebcastPreviewCjRpMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.livesdk.preview.base.BottomWidgetPriority;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.LivePreviewFansRedPacketExp;
import com.ss.android.ugc.aweme.feed.activities.PreviewActivitiesConfigType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.activities.comment.PreviewActivitiesCommentConfig;
import com.ss.android.ugc.aweme.feed.widget.activities.fansredpacket.PreviewActivitiesFansRedPacketConfig;
import com.ss.android.ugc.aweme.feed.widget.activities.luckybag.PreviewActivitiesLuckyBagConfig;
import com.ss.android.ugc.aweme.feed.widget.activities.pk.PreviewActivitiesPkConfig;
import com.ss.android.ugc.aweme.feed.widget.activities.poke.PreviewActivitiesPokeConfig;
import com.ss.android.ugc.aweme.feed.widget.activities.redpacket.PreviewActivitiesRedPacketConfig;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePreviewActivitiesWidget extends AbstractC916820ZrB implements InterfaceC924290a3E {
    public static final Lazy<LiveActivitiesPriority> B = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(844));

    /* renamed from: t, reason: collision with root package name */
    public Aweme f10146t;
    public AbstractC924270a3C v;
    public AbstractC924270a3C w;
    public final ArrayList<AbstractC924270a3C> u = new ArrayList<>();
    public final List<? extends PreviewSyncDataType> x = CollectionsKt__CollectionsKt.listOf((Object[]) new PreviewSyncDataType[]{PreviewSyncDataType.PREVIEW_PROMOTION_SYNC_DATA, PreviewSyncDataType.PREVIEW_FEATURED_CHAT_SYNC_DATA});
    public final C924240a39 y = new OnWRDSDataUpdateListener() { // from class: X.0a39
        public OnRoomDataSyncListener a;

        @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
        public final OnRoomDataSyncListener getDataSyncListener() {
            return this.a;
        }

        @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
        public final void setDataSyncListener(OnRoomDataSyncListener onRoomDataSyncListener) {
            this.a = onRoomDataSyncListener;
        }

        @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
        public final void LIZLLL(Object obj, String syncKey) {
            PreviewFeaturedChatSyncData previewFeaturedChatSyncData;
            PreviewPromotionSyncData previewPromotionSyncData;
            Intrinsics.checkNotNullParameter(syncKey, "syncKey");
            if (Intrinsics.areEqual(syncKey, "PreviewPromotionSyncData")) {
                if ((obj instanceof PreviewPromotionSyncData) && (previewPromotionSyncData = (PreviewPromotionSyncData) obj) != null) {
                    this.b.Nc(previewPromotionSyncData);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(syncKey, "PreviewFeaturedChatSyncData") && (obj instanceof PreviewFeaturedChatSyncData) && (previewFeaturedChatSyncData = (PreviewFeaturedChatSyncData) obj) != null) {
                PreviewPromotionSyncData previewPromotionSyncData2 = new PreviewPromotionSyncData();
                previewPromotionSyncData2.setIcon(previewFeaturedChatSyncData.b);
                previewPromotionSyncData2.setType(previewFeaturedChatSyncData.d);
                LinkedList<AbstractC915910Zpi> linkedList = new LinkedList<>();
                List<PreviewHotComment> listEmptyList = previewFeaturedChatSyncData.c;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                linkedList.addAll(listEmptyList);
                previewPromotionSyncData2.setHotCommentList(linkedList);
                this.b.Nc(previewPromotionSyncData2);
            }
        }
    };
    public final C924250a3A z = new OnMessageListener() { // from class: X.0a3A
        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
        public final void onMessage(IMessage iMessage) {
            WebcastPreviewCjRpMessage webcastPreviewCjRpMessage;
            if (LivePreviewFansRedPacketExp.LIZ().LIZLLL() && (iMessage instanceof WebcastPreviewCjRpMessage) && (webcastPreviewCjRpMessage = (WebcastPreviewCjRpMessage) iMessage) != null && webcastPreviewCjRpMessage.getFansRedPacket() != null) {
                PreviewPromotionSyncData previewPromotionSyncData = new PreviewPromotionSyncData();
                previewPromotionSyncData.setType(4);
                previewPromotionSyncData.setFansRedPacket(webcastPreviewCjRpMessage.getFansRedPacket());
                this.a.Nc(previewPromotionSyncData);
            }
        }
    };
    public final C924230a38 A = new OnMessageListener() { // from class: X.0a38
        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
        public final void onMessage(IMessage iMessage) {
            RoomCommentTopicMessage roomCommentTopicMessage;
            ArrayList<Long> arrayList;
            ArrayList<Long> arrayList2;
            if ((iMessage instanceof RoomCommentTopicMessage) && (roomCommentTopicMessage = (RoomCommentTopicMessage) iMessage) != null) {
                C922050Zzc unRecyclableData = this.a.getUnRecyclableData();
                if (unRecyclableData != null && (arrayList2 = unRecyclableData.LJIJI) != null && arrayList2.contains(Long.valueOf(roomCommentTopicMessage.getWRDSVersion()))) {
                    C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", "commentTopicMessageListener  has this wrdsVersion");
                    return;
                }
                C922050Zzc unRecyclableData2 = this.a.getUnRecyclableData();
                if (unRecyclableData2 != null && (arrayList = unRecyclableData2.LJIJI) != null) {
                    arrayList.add(Long.valueOf(roomCommentTopicMessage.getWRDSVersion()));
                }
                PreviewPromotionSyncData previewPromotionSyncData = new PreviewPromotionSyncData();
                previewPromotionSyncData.setIcon(roomCommentTopicMessage.b);
                previewPromotionSyncData.setType(roomCommentTopicMessage.d);
                LinkedList<AbstractC915910Zpi> linkedList = new LinkedList<>();
                List<PreviewTopicComment> listEmptyList = roomCommentTopicMessage.c;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                linkedList.addAll(listEmptyList);
                previewPromotionSyncData.setHotCommentList(linkedList);
                this.a.Nc(previewPromotionSyncData);
            }
        }
    };

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewActivitiesWidget";
    }

    @Override // X.AbstractC916820ZrB, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.ugp;
    }

    @Override // X.InterfaceC924290a3E
    public final Aweme getAweme() {
        return this.f10146t;
    }

    @Override // X.AbstractC916820ZrB
    public final InterfaceC916870ZrG ui() {
        return BottomWidgetPriority.ACTIVITIES_WIDGET;
    }

    @Override // X.InterfaceC924290a3E
    public final AbstractC924270a3C ya() {
        return this.w;
    }

    @Override // X.InterfaceC924290a3E
    public final C922050Zzc C3() {
        return getUnRecyclableData();
    }

    @Override // X.InterfaceC924290a3E
    public final VHPreviewContext Tc() {
        return Eh();
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LJII;
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        clear();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        super.Yh();
        Iterator<AbstractC924270a3C> it = this.u.iterator();
        while (it.hasNext()) {
            it.next().LJFF().LIZJ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        Iterator<AbstractC924270a3C> it = this.u.iterator();
        while (it.hasNext()) {
            it.next().LJFF().LIZIZ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        Iterator<AbstractC924270a3C> it = this.u.iterator();
        while (it.hasNext()) {
            it.next().LJFF().LIZ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        Iterator<AbstractC924270a3C> it = this.u.iterator();
        while (it.hasNext()) {
            it.next().LJFF().LIZLLL();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        super.Wh();
        Disposable disposableSubscribe = Eh().cl1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 392), 152));
        if (disposableSubscribe != null) {
            autoDispose(disposableSubscribe);
        }
    }

    public final void clear() {
        AbstractC924270a3C abstractC924270a3C = this.v;
        if (abstractC924270a3C != null) {
            je(abstractC924270a3C, false);
        }
        this.w = null;
        Iterator<T> it = this.x.iterator();
        while (it.hasNext()) {
            qi((PreviewSyncDataType) it.next(), this.y);
        }
        oi(MessageType.PREVIEW_FANS_RED_PACKET_MESSAGE.getIntType(), this.z);
        oi(MessageType.ROOM_COMMENT_TOPIC_MESSAGE.getIntType(), this.A);
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        super.ti();
        Iterator<AbstractC924270a3C> it = this.u.iterator();
        while (it.hasNext()) {
            it.next().LJFF().unBind();
        }
        clear();
    }

    @Override // X.InterfaceC924290a3E
    public final boolean T1(AbstractC924270a3C config) {
        PreviewActivitiesConfigType previewActivitiesConfigTypeLIZLLL;
        Intrinsics.checkNotNullParameter(config, "config");
        AbstractC924270a3C abstractC924270a3C = this.v;
        if (abstractC924270a3C != null && abstractC924270a3C.LIZJ() > config.LIZJ()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(config.LIZLLL());
        sb.append("  占位，当前占位的是 ");
        AbstractC924270a3C abstractC924270a3C2 = this.v;
        if (abstractC924270a3C2 != null) {
            previewActivitiesConfigTypeLIZLLL = abstractC924270a3C2.LIZLLL();
        } else {
            previewActivitiesConfigTypeLIZLLL = null;
        }
        sb.append(previewActivitiesConfigTypeLIZLLL);
        C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", StringBuilderCache.release(sb));
        this.v = config;
        return true;
    }

    @Override // X.InterfaceC924290a3E
    public final void b9(PreviewActivitiesPkConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, this.v)) {
            StringBuilder sb = StringBuilderCache.get();
            config.getClass();
            sb.append(PreviewActivitiesConfigType.PK);
            sb.append("  取消占位");
            C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", StringBuilderCache.release(sb));
            this.v = null;
        }
    }

    @Override // X.InterfaceC924290a3E
    public final void Nc(PreviewPromotionSyncData newData) {
        int iLIZJ;
        Intrinsics.checkNotNullParameter(newData, "newData");
        AbstractC924270a3C abstractC924270a3CWf = Wf(newData);
        if (abstractC924270a3CWf == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleData  ");
        sb.append(abstractC924270a3CWf.LIZLLL());
        C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", StringBuilderCache.release(sb));
        if (this.v != null) {
            int iLIZJ2 = abstractC924270a3CWf.LIZJ();
            AbstractC924270a3C abstractC924270a3C = this.v;
            if (abstractC924270a3C != null) {
                iLIZJ = abstractC924270a3C.LIZJ();
            } else {
                iLIZJ = -1;
            }
            if (iLIZJ2 < iLIZJ) {
                return;
            }
        }
        abstractC924270a3CWf.LJFF().LJ(newData);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        C920120ZwV c920120ZwV;
        C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", "onBind");
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.f10146t = aweme;
        Iterator<T> it = this.x.iterator();
        while (it.hasNext()) {
            Kg((PreviewSyncDataType) it.next(), this.y, false);
        }
        Lg(MessageType.PREVIEW_FANS_RED_PACKET_MESSAGE.getIntType(), this.z);
        if (C924320a3H.LIZ().LIZ()) {
            Lg(MessageType.ROOM_COMMENT_TOPIC_MESSAGE.getIntType(), this.A);
        }
        Iterator<AbstractC924270a3C> it2 = this.u.iterator();
        while (it2.hasNext()) {
            it2.next().LJFF().onBind();
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS59S0100000_22(this, 29));
        }
    }

    @Override // X.InterfaceC924290a3E
    public final AbstractC924270a3C Wf(PreviewPromotionSyncData previewPromotionSyncData) {
        AbstractC924270a3C next;
        Intrinsics.checkNotNullParameter(previewPromotionSyncData, "previewPromotionSyncData");
        Iterator<AbstractC924270a3C> it = this.u.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                AbstractC924270a3C abstractC924270a3C = next;
                boolean zLIZIZ = abstractC924270a3C.LIZIZ(previewPromotionSyncData);
                if (zLIZIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(abstractC924270a3C.LIZLLL());
                    sb.append("  可以消费数据}");
                    C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", StringBuilderCache.release(sb));
                    break;
                }
                if (zLIZIZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    @Override // X.InterfaceC924290a3E
    public final void je(AbstractC924270a3C config, boolean z) {
        InterfaceC924260a3B interfaceC924260a3BLJFF;
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, this.v)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(config.LIZLLL());
            sb.append("  隐藏");
            C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", StringBuilderCache.release(sb));
            AbstractC924270a3C abstractC924270a3C = this.v;
            if (abstractC924270a3C != null && (interfaceC924260a3BLJFF = abstractC924270a3C.LJFF()) != null) {
                interfaceC924260a3BLJFF.clear();
            }
            this.v = null;
            AbstractC916820ZrB.vi(this, z, 3);
            ViewGroup viewGroup = this.containerView;
            if ((viewGroup instanceof ViewGroup) && viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
        }
    }

    @Override // X.AbstractC916820ZrB, X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        C920120ZwV c920120ZwV;
        Aweme aweme = null;
        if ((vHPreviewContext instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContext) != null) {
            aweme = c920120ZwV.x2;
        }
        this.u.clear();
        ArrayList<AbstractC924270a3C> arrayList = this.u;
        arrayList.add(new PreviewActivitiesLuckyBagConfig(this));
        arrayList.add(new PreviewActivitiesCommentConfig(this));
        arrayList.add(new PreviewActivitiesRedPacketConfig(this));
        arrayList.add(new PreviewActivitiesPkConfig(this));
        if (LivePreviewFansRedPacketExp.LIZ().LIZLLL()) {
            arrayList.add(new PreviewActivitiesFansRedPacketConfig(this));
        }
        arrayList.add(new PreviewActivitiesPokeConfig(this));
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS75S0000000_22(3));
        }
        C197301121g.LIZIZ(this.u, new ALambdaS495S0200000_22(vHPreviewContext, aweme, 90));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canLoad  ");
        sb.append(!this.u.isEmpty());
        C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", StringBuilderCache.release(sb));
        return !this.u.isEmpty();
    }

    @Override // X.InterfaceC924290a3E
    public final boolean K4(AbstractC924270a3C newConfig, boolean z) {
        Context context;
        int visibility;
        InterfaceC924260a3B interfaceC924260a3BLJFF;
        InterfaceC924260a3B interfaceC924260a3BLJFF2;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(newConfig.LIZLLL());
        sb.append("  尝试展示");
        C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", StringBuilderCache.release(sb));
        Fragment fragment = Eh().z;
        C0BH7 c0bh7LJ = null;
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        if (context == null) {
            return false;
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            visibility = viewGroup.getVisibility();
        } else {
            visibility = 8;
        }
        if (visibility == 8) {
            AbstractC924270a3C abstractC924270a3C = this.v;
            if (abstractC924270a3C == null || abstractC924270a3C.LIZJ() <= newConfig.LIZJ()) {
                ViewGroup viewGroup2 = this.containerView;
                if (!(viewGroup2 instanceof ViewGroup)) {
                    viewGroup2 = null;
                }
                if (wi(null, null, new C916610Zqq(viewGroup2, C925080a4V.LIZJ))) {
                    this.v = newConfig;
                    InterfaceC924260a3B interfaceC924260a3BLJFF3 = newConfig.LJFF();
                    if (interfaceC924260a3BLJFF3 != null) {
                        interfaceC924260a3BLJFF3.LJFF();
                    }
                    ViewGroup viewGroup3 = this.containerView;
                    if ((viewGroup3 instanceof ViewGroup) && viewGroup3 != null && viewGroup3.getChildCount() == 0) {
                        ViewGroup viewGroup4 = this.containerView;
                        if ((viewGroup4 instanceof ViewGroup) && viewGroup4 != null) {
                            AbstractC924270a3C abstractC924270a3C2 = this.v;
                            if (abstractC924270a3C2 != null) {
                                c0bh7LJ = abstractC924270a3C2.LJ();
                            }
                            viewGroup4.addView(c0bh7LJ);
                        }
                    }
                    this.w = newConfig;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(newConfig.LIZLLL());
                    sb2.append("  展示成功");
                    C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", StringBuilderCache.release(sb2));
                }
                return true;
            }
        } else {
            if (Intrinsics.areEqual(this.v, newConfig)) {
                AbstractC924270a3C abstractC924270a3C3 = this.v;
                if (abstractC924270a3C3 != null && (interfaceC924260a3BLJFF2 = abstractC924270a3C3.LJFF()) != null) {
                    interfaceC924260a3BLJFF2.LJI();
                }
                ViewGroup viewGroup5 = this.containerView;
                if ((viewGroup5 instanceof ViewGroup) && viewGroup5 != null && viewGroup5.getChildCount() == 0) {
                    ViewGroup viewGroup6 = this.containerView;
                    if ((viewGroup6 instanceof ViewGroup) && viewGroup6 != null) {
                        AbstractC924270a3C abstractC924270a3C4 = this.v;
                        if (abstractC924270a3C4 != null) {
                            c0bh7LJ = abstractC924270a3C4.LJ();
                        }
                        viewGroup6.addView(c0bh7LJ);
                    }
                }
                this.w = newConfig;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(newConfig.LIZLLL());
                sb3.append("  更新数据");
                C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", StringBuilderCache.release(sb3));
                return true;
            }
            if (z) {
                AbstractC924270a3C abstractC924270a3C5 = this.v;
                if (abstractC924270a3C5 != null && abstractC924270a3C5.LIZJ() > newConfig.LIZJ()) {
                    return false;
                }
                AbstractC916820ZrB.vi(this, false, 7);
                ViewGroup viewGroup7 = this.containerView;
                if ((viewGroup7 instanceof ViewGroup) && viewGroup7 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup7);
                }
                AbstractC924270a3C abstractC924270a3C6 = this.v;
                if (abstractC924270a3C6 != null && (interfaceC924260a3BLJFF = abstractC924270a3C6.LJFF()) != null) {
                    interfaceC924260a3BLJFF.clear();
                }
                ViewGroup viewGroup8 = this.containerView;
                if (!(viewGroup8 instanceof ViewGroup)) {
                    viewGroup8 = null;
                }
                if (wi(null, null, new C916610Zqq(viewGroup8, C925080a4V.LIZJ))) {
                    this.v = newConfig;
                    this.w = newConfig;
                    InterfaceC924260a3B interfaceC924260a3BLJFF4 = newConfig.LJFF();
                    if (interfaceC924260a3BLJFF4 != null) {
                        interfaceC924260a3BLJFF4.LJFF();
                    }
                    ViewGroup viewGroup9 = this.containerView;
                    if ((viewGroup9 instanceof ViewGroup) && viewGroup9 != null) {
                        AbstractC924270a3C abstractC924270a3C7 = this.v;
                        if (abstractC924270a3C7 != null) {
                            c0bh7LJ = abstractC924270a3C7.LJ();
                        }
                        viewGroup9.addView(c0bh7LJ);
                    }
                }
                return true;
            }
        }
        return false;
    }
}
