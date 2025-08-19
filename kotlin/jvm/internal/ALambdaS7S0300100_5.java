package kotlin.jvm.internal;

import X.AbstractC311190C1q;
import X.C04YE;
import X.C0PRG;
import X.C0PWW;
import X.C12M5;
import X.C268680AYd;
import X.C269700Aar;
import X.C270760AcZ;
import X.C270860Acj;
import X.C650330PWa;
import X.C651350PZy;
import X.InterfaceC1162704Zy;
import X.InterfaceC270380Abx;
import X.InterfaceC271390Ada;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.TriggerType;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.WantListenItemViewHolder;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.core.strategey.KtvComponentSingleBroadcastStrategy;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ALambdaS7S0300100_5 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS7S0300100_5 aLambdaS7S0300100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentSingleBroadcastStrategy: add_song_prepare_apply_permit, success, ");
        sb.append(c12m5.logId);
        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
        KtvComponentSingleBroadcastStrategy ktvComponentSingleBroadcastStrategy = (KtvComponentSingleBroadcastStrategy) aLambdaS7S0300100_5.l2;
        ((IBaseUser) aLambdaS7S0300100_5.l1).getIdString();
        DataCenter dataCenter = ktvComponentSingleBroadcastStrategy.a.getDataCenter();
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_ktv_component_init_link", new C269700Aar(8, 6));
        }
        ToastUtil.centerToast(R.string.__res_0x7f119dc4);
        ((C04YE) aLambdaS7S0300100_5.l0).accept(Boolean.TRUE);
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiAddSongPrepareApplyPermit, System.currentTimeMillis() - aLambdaS7S0300100_5.j3, c12m5.logId, new JSONObject());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS7S0300100_5 r9, java.lang.Object r10) throws org.json.JSONException {
        /*
            X.12M5 r10 = (X.C12M5) r10
            java.lang.Object r0 = r9.l2
            X.0C1q r0 = (X.AbstractC311190C1q) r0
            r2 = 0
            r0.e = r2
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor r1 = com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LIZ
            java.lang.Object r0 = r9.l1
            com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex r0 = (com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex) r0
            long r4 = r0.getEmojiId()
            java.lang.Object r0 = r9.l1
            com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex r0 = (com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex) r0
            int r3 = r0.getEmojiType()
            long r6 = r9.j3
            java.lang.String r8 = r10.logId
            r1.getClass()
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LJLJL(r3, r4, r6, r8)
            java.lang.Object r0 = r9.l2
            X.0C1q r0 = (X.AbstractC311190C1q) r0
            X.05sE r1 = r0.getViewInterface()
            X.0AZ5 r1 = (X.C0AZ5) r1
            if (r1 == 0) goto L38
            DATA r0 = r10.LIZJ
            X.0A2M r0 = (X.C0A2M) r0
            r1.onSendDynamicEmojiSuccess(r0)
        L38:
            java.lang.Object r0 = r9.l1
            com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex r0 = (com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex) r0
            com.bytedance.android.live.liveinteract.videotalk.emoji.model.EmojiCustomizedRandomResource r4 = r0.getCustomizedRandomResource()
            if (r4 == 0) goto La6
            java.lang.Object r3 = r9.l0
            kotlin.jvm.internal.Ref$LongRef r3 = (kotlin.jvm.internal.Ref.LongRef) r3
            java.lang.Object r6 = r9.l1
            com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex r6 = (com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex) r6
            boolean r0 = r4.isRandomEmoji()
            if (r0 == 0) goto La6
            int r1 = r4.getStatus()
            r0 = 1
            if (r1 == r0) goto Lbb
            int r1 = r4.getType()
            if (r1 == r0) goto La9
            r0 = 2
            if (r1 == r0) goto Lb1
            java.lang.String r5 = ""
        L62:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            r0 = r0 ^ 1
            if (r0 == 0) goto La6
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.util.Map<java.lang.Long, java.lang.Integer>> r4 = X.C0C07.LLJJJJLIIL
            java.lang.Object r3 = r4.LIZ()
            java.util.Map r3 = (java.util.Map) r3
            long r0 = r6.getEmojiId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r0 = r3.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L89
            int r2 = r0.intValue()
            r0 = 3
            if (r2 >= r0) goto La3
        L89:
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r5)
            int r2 = r2 + 1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            long r0 = r6.getEmojiId()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r3.put(r1, r0)
            X.C289910BHu.LJ(r4, r3)
        La3:
            X.C289910BHu.LJ(r4, r3)
        La6:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La9:
            r0 = 2131857454(0x7f11902e, float:1.9348668E38)
            java.lang.String r5 = X.C1621630sBy.LJJIII(r0)
            goto Lb8
        Lb1:
            r0 = 2131857453(0x7f11902d, float:1.9348666E38)
            java.lang.String r5 = X.C1621630sBy.LJJIII(r0)
        Lb8:
            if (r5 == 0) goto La6
            goto L62
        Lbb:
            long r3 = r3.element
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto La6
            java.lang.String r0 = "已公开，所有人可见"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto La6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS7S0300100_5.invoke$0(kotlin.jvm.internal.ALambdaS7S0300100_5, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0300100_5 aLambdaS7S0300100_5, Object obj) {
        Integer searchIndex;
        List<MusicPanel> list;
        String strLIZLLL = C270760AcZ.LIZLLL();
        String strLIZJ = C270760AcZ.LIZJ();
        long j = aLambdaS7S0300100_5.j3;
        String strLJI = C270760AcZ.LJI();
        String fromRequestType = ((MusicPanel) aLambdaS7S0300100_5.l1).getFromRequestType();
        C270860Acj c270860AcjRa0 = null;
        if (Intrinsics.areEqual(((MusicPanel) aLambdaS7S0300100_5.l1).getFromRequestType(), "search")) {
            searchIndex = ((MusicPanel) aLambdaS7S0300100_5.l1).getSearchIndex();
        } else {
            searchIndex = null;
        }
        C651350PZy.LIZ(j, searchIndex, strLIZLLL, strLIZJ, "open", strLJI, fromRequestType, ((MusicPanel) aLambdaS7S0300100_5.l1).getSearchId(), ((MusicPanel) aLambdaS7S0300100_5.l1).getSearchRequestId());
        ((InterfaceC270380Abx) aLambdaS7S0300100_5.l0).LIZ(true);
        InterfaceC271390Ada interfaceC271390Ada = ((BaseOrderSongViewModel) aLambdaS7S0300100_5.l2).a;
        if (interfaceC271390Ada != null) {
            c270860AcjRa0 = interfaceC271390Ada.ra0(FirstLevelTab.MySongTab.getValue(), "favorite");
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        if (c270860AcjRa0 != null && (list = c270860AcjRa0.LJFF) != null && (!list.isEmpty())) {
            arrayList.addAll(c270860AcjRa0.LJFF);
        }
        long j2 = aLambdaS7S0300100_5.j3;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MusicPanel musicPanel = (MusicPanel) it.next();
            if (musicPanel.getMusic().LJIILIIL() == j2) {
                musicPanel.getMusic().LJJJ(true);
                z = true;
            }
        }
        if (!z) {
            ((MusicPanel) aLambdaS7S0300100_5.l1).getMusic().LJJJ(true);
            arrayList.add((MusicPanel) aLambdaS7S0300100_5.l1);
        }
        ((BaseOrderSongViewModel) aLambdaS7S0300100_5.l2).g.setValue((MusicPanel) aLambdaS7S0300100_5.l1);
        if (c270860AcjRa0 != null) {
            BaseOrderSongViewModel baseOrderSongViewModel = (BaseOrderSongViewModel) aLambdaS7S0300100_5.l2;
            c270860AcjRa0.LJFF.clear();
            c270860AcjRa0.LJFF.addAll(arrayList);
            InterfaceC271390Ada interfaceC271390Ada2 = baseOrderSongViewModel.a;
            if (interfaceC271390Ada2 != null) {
                interfaceC271390Ada2.QV0(c270860AcjRa0);
            }
            baseOrderSongViewModel.Jw();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S0300100_5 aLambdaS7S0300100_5, Object obj) {
        Integer searchIndex;
        List<MusicPanel> list;
        String strLIZLLL = C270760AcZ.LIZLLL();
        String strLIZJ = C270760AcZ.LIZJ();
        long j = aLambdaS7S0300100_5.j3;
        String strLJI = C270760AcZ.LJI();
        String fromRequestType = ((MusicPanel) aLambdaS7S0300100_5.l1).getFromRequestType();
        C270860Acj c270860AcjRa0 = null;
        if (Intrinsics.areEqual(((MusicPanel) aLambdaS7S0300100_5.l1).getFromRequestType(), "search")) {
            searchIndex = ((MusicPanel) aLambdaS7S0300100_5.l1).getSearchIndex();
        } else {
            searchIndex = null;
        }
        C651350PZy.LIZ(j, searchIndex, strLIZLLL, strLIZJ, "close", strLJI, fromRequestType, ((MusicPanel) aLambdaS7S0300100_5.l1).getSearchId(), ((MusicPanel) aLambdaS7S0300100_5.l1).getSearchRequestId());
        ((InterfaceC270380Abx) aLambdaS7S0300100_5.l0).LIZ(false);
        InterfaceC271390Ada interfaceC271390Ada = ((BaseOrderSongViewModel) aLambdaS7S0300100_5.l2).a;
        if (interfaceC271390Ada != null) {
            c270860AcjRa0 = interfaceC271390Ada.ra0(FirstLevelTab.MySongTab.getValue(), "favorite");
        }
        ArrayList arrayList = new ArrayList();
        if (c270860AcjRa0 != null && (list = c270860AcjRa0.LJFF) != null && (!list.isEmpty())) {
            arrayList.addAll(c270860AcjRa0.LJFF);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((MusicPanel) it.next()).getMusic().LJIILIIL() == aLambdaS7S0300100_5.j3) {
                it.remove();
                break;
            }
        }
        if (c270860AcjRa0 != null) {
            BaseOrderSongViewModel baseOrderSongViewModel = (BaseOrderSongViewModel) aLambdaS7S0300100_5.l2;
            c270860AcjRa0.LJFF.clear();
            c270860AcjRa0.LJFF.addAll(arrayList);
            InterfaceC271390Ada interfaceC271390Ada2 = baseOrderSongViewModel.a;
            if (interfaceC271390Ada2 != null) {
                interfaceC271390Ada2.QV0(c270860AcjRa0);
            }
            baseOrderSongViewModel.Jw();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S0300100_5 aLambdaS7S0300100_5, Object obj) {
        List<Long> arrayList;
        WantListenItemViewHolder wantListenItemViewHolder;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<List<Long>> mutableLiveData;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl12;
        C0PWW value2;
        MutableLiveData<List<Long>> mutableLiveData2;
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((KtvComponentOrderSongViewModel) aLambdaS7S0300100_5.l2).W.LIZ = false;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ == null || (interfaceC1162704ZyEl12 = c650330PWaLIZ.el1()) == null || (value2 = interfaceC1162704ZyEl12.getValue()) == null || (mutableLiveData2 = value2.l) == null || (arrayList = mutableLiveData2.getValue()) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(Long.valueOf(aLambdaS7S0300100_5.j3));
        C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
        if (c650330PWaLIZ2 != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ2.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.l) != null) {
            mutableLiveData.setValue(arrayList);
        }
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) aLambdaS7S0300100_5.l1;
        if ((viewHolder instanceof WantListenItemViewHolder) && (wantListenItemViewHolder = (WantListenItemViewHolder) viewHolder) != null) {
            wantListenItemViewHolder.LLLJ((MusicPanel) aLambdaS7S0300100_5.l0, TriggerType.Manual);
        }
        if (!((KtvComponentOrderSongViewModel) aLambdaS7S0300100_5.l2).T) {
            ToastUtil.centerToast(R.string.__res_0x7f119f38);
            ((KtvComponentOrderSongViewModel) aLambdaS7S0300100_5.l2).T = true;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0300100_5(long j, MusicPanel musicPanel, InterfaceC270380Abx interfaceC270380Abx, BaseOrderSongViewModel baseOrderSongViewModel, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l1 = musicPanel;
        this.l0 = interfaceC270380Abx;
        this.l2 = baseOrderSongViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0300100_5(KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel, long j, RecyclerView.ViewHolder viewHolder, MusicPanel musicPanel, int i) {
        super(1);
        this.$t = i;
        this.l2 = ktvComponentOrderSongViewModel;
        this.j3 = j;
        this.l1 = viewHolder;
        this.l0 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0300100_5(AbstractC311190C1q abstractC311190C1q, ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex, long j, Ref.LongRef longRef, int i) {
        super(1);
        this.$t = i;
        this.l2 = abstractC311190C1q;
        this.l1 = iTalkRoomDynamicEmojiFlex;
        this.j3 = j;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS7S0300100_5) (LINE:84213760) kotlin.jvm.internal.ALambdaS7S0300100_5.$t int, block:B:2:0x0000 */
    public ALambdaS7S0300100_5(KtvComponentSingleBroadcastStrategy ktvComponentSingleBroadcastStrategy, KtvComponentSingleBroadcastStrategy ktvComponentSingleBroadcastStrategy2, IBaseUser iBaseUser, C04YE<Boolean> c04ye, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l2 = ktvComponentSingleBroadcastStrategy;
        this.l1 = ktvComponentSingleBroadcastStrategy2;
        this.l0 = iBaseUser;
        this.j3 = c04ye;
    }
}
