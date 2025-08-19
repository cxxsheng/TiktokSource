package kotlin.jvm.internal;

import X.C0S0W;
import X.C0S0Y;
import X.C1093580eSH;
import X.C1361020lPd;
import X.C1361030lPe;
import X.C1379050lsi;
import X.C1379610ltc;
import X.C1380440lux;
import X.C1387700m6f;
import X.C1388090m7I;
import X.C1402990mVK;
import X.C1403170mVc;
import X.C21629519e6;
import X.C716270RwU;
import X.C716280RwV;
import X.C744740T3d;
import X.C759160TjT;
import X.C983003m5;
import X.InterfaceC1379550ltW;
import X.InterfaceC1380650lvI;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.component.MomentFeedBridgeComponent;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.memories.data.pastmemory.AwemeMemoryOffer;
import com.ss.android.ugc.aweme.memories.data.pastmemory.MemoryStruct;
import com.ss.android.ugc.aweme.memories.settings.FlashbackSingleLiveForceImage;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.CustomStickerWrapper;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.IMStickerListView;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView;
import com.ss.android.ugc.aweme.view.DuxPopoverPrompt;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.IMStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes24.dex */
public class ALambdaS79S0201000_29 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0201000_29(int i, Bundle bundle, Uri uri, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = bundle;
        this.l1 = uri;
    }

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS79S0201000_29 aLambdaS79S0201000_29, Object obj) {
        ((C1361020lPd) aLambdaS79S0201000_29.l1).LIZ.setBackground(ContextCompat.getDrawable((Context) aLambdaS79S0201000_29.l0, aLambdaS79S0201000_29.i2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS79S0201000_29 aLambdaS79S0201000_29, Object obj) {
        ((C1361030lPe) aLambdaS79S0201000_29.l1).LIZ.setBackground(ContextCompat.getDrawable((Context) aLambdaS79S0201000_29.l0, aLambdaS79S0201000_29.i2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS79S0201000_29 aLambdaS79S0201000_29, Object obj) {
        boolean z;
        LaunchConfig launcherConfig = (LaunchConfig) obj;
        Intrinsics.checkNotNullParameter(launcherConfig, "$this$launcherConfig");
        if ((aLambdaS79S0201000_29.i2 & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        launcherConfig.setHasAweme(z);
        launcherConfig.setVerifyAuthorization(false);
        launcherConfig.mob(new ALambdaS913S0100000_29((Uri) aLambdaS79S0201000_29.l1, 481));
        C1388090m7I.LIZ(launcherConfig, (Bundle) aLambdaS79S0201000_29.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS79S0201000_29 aLambdaS79S0201000_29, Object obj) {
        VideoItemParams videoItemParams;
        C1403170mVc notifyChangeMomentFeedHolderSyncState = (C1403170mVc) obj;
        Intrinsics.checkNotNullParameter(notifyChangeMomentFeedHolderSyncState, "$this$notifyChangeMomentFeedHolderSyncState");
        C983003m5<C1402990mVK> c983003m5 = notifyChangeMomentFeedHolderSyncState.LIZIZ;
        Triple triple = (Triple) aLambdaS79S0201000_29.l0;
        IFeedViewHolder iFeedViewHolderLJLIL = ((MomentFeedBridgeComponent) aLambdaS79S0201000_29.l1).LJLIL(aLambdaS79S0201000_29.i2);
        VideoItemParams videoItemParams2 = null;
        if (iFeedViewHolderLJLIL != null) {
            videoItemParams = iFeedViewHolderLJLIL.getVideoItemParams();
        } else {
            videoItemParams = null;
        }
        IFeedViewHolder iFeedViewHolderLJLIL2 = ((MomentFeedBridgeComponent) aLambdaS79S0201000_29.l1).LJLIL(aLambdaS79S0201000_29.i2 + 1);
        if (iFeedViewHolderLJLIL2 != null) {
            videoItemParams2 = iFeedViewHolderLJLIL2.getVideoItemParams();
        }
        c983003m5.setValue(new C1402990mVK(triple, videoItemParams, videoItemParams2, Integer.valueOf(aLambdaS79S0201000_29.i2), Integer.valueOf(aLambdaS79S0201000_29.i2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS79S0201000_29 aLambdaS79S0201000_29, Object obj) {
        String str;
        String title;
        CustomStickerWrapper customStickerWrapper;
        CustomSticker sticker;
        CustomSticker it = (CustomSticker) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setExtend(!it.getExtend());
        Function2<String, String, Unit> function2 = ((IMStickerListView) aLambdaS79S0201000_29.l0).b.LJ;
        IMStickerListView.IMStickerRecyclerViewAdapter iMStickerRecyclerViewAdapter = (IMStickerListView.IMStickerRecyclerViewAdapter) aLambdaS79S0201000_29.l1;
        C1379050lsi c1379050lsi = iMStickerRecyclerViewAdapter.a;
        if (c1379050lsi == null || (str = c1379050lsi.LIZIZ) == null) {
            str = "表情";
        }
        List<CustomStickerWrapper> list = iMStickerRecyclerViewAdapter.b;
        if (list == null || (customStickerWrapper = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(list, aLambdaS79S0201000_29.i2)) == null || (sticker = customStickerWrapper.getSticker()) == null || (title = sticker.getTitle()) == null) {
            title = "";
        }
        function2.invoke(str, title);
        ((IMStickerListView.IMStickerRecyclerViewAdapter) aLambdaS79S0201000_29.l1).notifyItemChanged(aLambdaS79S0201000_29.i2);
        IMStickerListView.IMStickerRecyclerViewAdapter iMStickerRecyclerViewAdapter2 = (IMStickerListView.IMStickerRecyclerViewAdapter) aLambdaS79S0201000_29.l1;
        iMStickerRecyclerViewAdapter2.LLLLIL(iMStickerRecyclerViewAdapter2.c, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS79S0201000_29 aLambdaS79S0201000_29, Object obj) {
        String str;
        String title;
        CustomStickerWrapper customStickerWrapper;
        CustomSticker sticker;
        CustomSticker it = (CustomSticker) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setExtend(!it.getExtend());
        InterfaceC1379550ltW interfaceC1379550ltW = ((IMStickerRecyclerViewContainer) aLambdaS79S0201000_29.l0).d;
        IMStickerRecyclerViewContainer.IMStickerRecyclerViewAdapter iMStickerRecyclerViewAdapter = (IMStickerRecyclerViewContainer.IMStickerRecyclerViewAdapter) aLambdaS79S0201000_29.l1;
        C1379050lsi c1379050lsi = iMStickerRecyclerViewAdapter.a;
        if (c1379050lsi == null || (str = c1379050lsi.LIZIZ) == null) {
            str = "表情";
        }
        List<CustomStickerWrapper> list = iMStickerRecyclerViewAdapter.b;
        if (list == null || (customStickerWrapper = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(list, aLambdaS79S0201000_29.i2)) == null || (sticker = customStickerWrapper.getSticker()) == null || (title = sticker.getTitle()) == null) {
            title = "";
        }
        EditStickerPanelMobHelperKt.LJIIIZ(str, title, interfaceC1379550ltW, true);
        ((IMStickerRecyclerViewContainer.IMStickerRecyclerViewAdapter) aLambdaS79S0201000_29.l1).notifyItemChanged(aLambdaS79S0201000_29.i2);
        IMStickerRecyclerViewContainer.IMStickerRecyclerViewAdapter iMStickerRecyclerViewAdapter2 = (IMStickerRecyclerViewContainer.IMStickerRecyclerViewAdapter) aLambdaS79S0201000_29.l1;
        iMStickerRecyclerViewAdapter2.LLLLIL(iMStickerRecyclerViewAdapter2.c, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS79S0201000_29 aLambdaS79S0201000_29, Object obj) {
        Boolean boolValueOf;
        CustomSticker it = (CustomSticker) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MyStickerListView.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = (MyStickerListView.MyStickerRecyclerViewAdapter) aLambdaS79S0201000_29.l1;
        CustomSticker sticker = myStickerRecyclerViewAdapter.a.get(aLambdaS79S0201000_29.i2).getSticker();
        View view = ((C1380440lux) ((RecyclerView.ViewHolder) aLambdaS79S0201000_29.l0)).a;
        final MyStickerListView.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter2 = (MyStickerListView.MyStickerRecyclerViewAdapter) aLambdaS79S0201000_29.l1;
        final int i = aLambdaS79S0201000_29.i2;
        InterfaceC1380650lvI interfaceC1380650lvI = new InterfaceC1380650lvI() { // from class: X.0lv4
            @Override // X.InterfaceC1380650lvI
            public final void onFail() {
            }

            @Override // X.InterfaceC1380650lvI
            public final void onSuccess() {
                myStickerRecyclerViewAdapter2.a.remove(i);
                myStickerRecyclerViewAdapter2.notifyDataSetChanged();
            }
        };
        if (sticker != null) {
            C744740T3d c744740T3d = myStickerRecyclerViewAdapter.e;
            if (c744740T3d != null) {
                boolValueOf = Boolean.valueOf(c744740T3d.LIZLLL());
            } else {
                boolValueOf = null;
            }
            if (!C759160TjT.LIZLLL(boolValueOf)) {
                Context context = myStickerRecyclerViewAdapter.f.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Activity activityLIZ = ContextExtKt.LIZ(context);
                if (activityLIZ != null) {
                    C744740T3d c744740T3dLIZIZ = C716270RwU.LIZIZ(activityLIZ, new C0S0W(CollectionsKt__CollectionsJVMKt.listOf(new C0S0Y("删除", Integer.valueOf(R.drawable.__res_0x7f082591), true, null, new ALambdaS107S0400000_29(myStickerRecyclerViewAdapter, myStickerRecyclerViewAdapter.f, sticker, interfaceC1380650lvI, 17), 8)), null), new C716280RwV(view, 48, DuxPopoverPrompt.ArrowLocation.MIDDLE));
                    myStickerRecyclerViewAdapter.e = c744740T3dLIZIZ;
                    c744740T3dLIZIZ.LJFF(-((int) UIUtils.dip2Px(2.5f)), 0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS79S0201000_29 aLambdaS79S0201000_29, Object obj) {
        Boolean boolValueOf;
        CustomSticker it = (CustomSticker) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = (MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) aLambdaS79S0201000_29.l1;
        CustomSticker sticker = myStickerRecyclerViewAdapter.a.get(aLambdaS79S0201000_29.i2).getSticker();
        View view = ((C1379610ltc) ((RecyclerView.ViewHolder) aLambdaS79S0201000_29.l0)).a;
        final MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter2 = (MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) aLambdaS79S0201000_29.l1;
        final int i = aLambdaS79S0201000_29.i2;
        InterfaceC1380650lvI interfaceC1380650lvI = new InterfaceC1380650lvI() { // from class: X.0ltg
            @Override // X.InterfaceC1380650lvI
            public final void onFail() {
            }

            @Override // X.InterfaceC1380650lvI
            public final void onSuccess() {
                myStickerRecyclerViewAdapter2.a.remove(i);
                myStickerRecyclerViewAdapter2.notifyDataSetChanged();
            }
        };
        if (sticker != null) {
            C744740T3d c744740T3d = myStickerRecyclerViewAdapter.e;
            if (c744740T3d != null) {
                boolValueOf = Boolean.valueOf(c744740T3d.LIZLLL());
            } else {
                boolValueOf = null;
            }
            if (!C759160TjT.LIZLLL(boolValueOf)) {
                Context context = myStickerRecyclerViewAdapter.f.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Activity activityLIZ = ContextExtKt.LIZ(context);
                if (activityLIZ != null) {
                    C744740T3d c744740T3dLIZIZ = C716270RwU.LIZIZ(activityLIZ, new C0S0W(CollectionsKt__CollectionsJVMKt.listOf(new C0S0Y("删除", Integer.valueOf(R.drawable.__res_0x7f082591), true, null, new ALambdaS107S0400000_29(myStickerRecyclerViewAdapter, myStickerRecyclerViewAdapter.f, sticker, interfaceC1380650lvI, 18), 8)), null), new C716280RwV(view, 48, DuxPopoverPrompt.ArrowLocation.MIDDLE));
                    myStickerRecyclerViewAdapter.e = c744740T3dLIZIZ;
                    c744740T3dLIZIZ.LJFF(-((int) UIUtils.dip2Px(2.5f)), 0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS79S0201000_29 aLambdaS79S0201000_29, Object obj) {
        int size;
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        MemoryStruct memoryStruct = (MemoryStruct) obj;
        if (memoryStruct.getStatus_code() == 0) {
            ((AwemeMemoryOffer) aLambdaS79S0201000_29.l1).LIZIZ = memoryStruct.getCursor();
            ((AwemeMemoryOffer) aLambdaS79S0201000_29.l1).LIZJ = memoryStruct.getHas_more();
            ((AwemeMemoryOffer) aLambdaS79S0201000_29.l1).LIZLLL = Long.valueOf(memoryStruct.getTotal());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchAweme: request: ");
            sb.append(aLambdaS79S0201000_29.i2);
            sb.append(" response: ");
            List<Aweme> aweme_list = memoryStruct.getAweme_list();
            if (aweme_list != null) {
                size = aweme_list.size();
            } else {
                size = 0;
            }
            sb.append(size);
            sb.append(" total: ");
            sb.append(memoryStruct.getTotal());
            C1387700m6f.LIZ(StringBuilderCache.release(sb));
            List<Aweme> aweme_list2 = memoryStruct.getAweme_list();
            if (aweme_list2 != null && !aweme_list2.isEmpty()) {
                List<Aweme> aweme_list3 = memoryStruct.getAweme_list();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : aweme_list3) {
                    Aweme aweme = (Aweme) obj2;
                    if (!C1093580eSH.LIZIZ.LIZIZ().LJ(aweme) && !aweme.isSharePost) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Aweme aweme2 = (Aweme) it.next();
                    if (C21629519e6.LJJJJZI(aweme2) && ((Boolean) FlashbackSingleLiveForceImage.LIZ.getValue()).booleanValue() && (list = aweme2.images) != null && (imageUrlStruct = list.get(0)) != null) {
                        imageUrlStruct.clipType = 2;
                    }
                    arrayList2.add(new Memory.AwemeMemory(aweme2));
                }
                Continuation continuation = (Continuation) aLambdaS79S0201000_29.l0;
                Pair pair = new Pair(0, arrayList2);
                Result.m1866constructorimpl(pair);
                continuation.resumeWith(pair);
            } else {
                Continuation continuation2 = (Continuation) aLambdaS79S0201000_29.l0;
                Pair pair2 = new Pair(0, CollectionsKt__CollectionsKt.emptyList());
                Result.m1866constructorimpl(pair2);
                continuation2.resumeWith(pair2);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetchAweme error: code: ");
            sb2.append(memoryStruct.getStatus_code());
            sb2.append(" msg: ");
            sb2.append(memoryStruct.getStatus_msg());
            C1387700m6f.LJ(StringBuilderCache.release(sb2));
            Continuation continuation3 = (Continuation) aLambdaS79S0201000_29.l0;
            Pair pair3 = new Pair(2, CollectionsKt__CollectionsKt.emptyList());
            Result.m1866constructorimpl(pair3);
            continuation3.resumeWith(pair3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0201000_29(C1361020lPd c1361020lPd, Context context, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c1361020lPd;
        this.l0 = context;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0201000_29(MyStickerListView.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter, int i, RecyclerView.ViewHolder viewHolder, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = myStickerRecyclerViewAdapter;
        this.i2 = i;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS79S0201000_29(AwemeMemoryOffer awemeMemoryOffer, AwemeMemoryOffer awemeMemoryOffer2, int i, Continuation<? super Pair<Integer, ? extends List<Memory.AwemeMemory>>> continuation) {
        super(1);
        this.$t = continuation;
        this.l1 = awemeMemoryOffer;
        this.i2 = awemeMemoryOffer2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS79S0201000_29(Triple triple, Triple<Integer, Float, Integer> triple2, MomentFeedBridgeComponent momentFeedBridgeComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = triple;
        this.l1 = triple2;
        this.i2 = momentFeedBridgeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0201000_29(C1361030lPe c1361030lPe, Context context, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c1361030lPe;
        this.l0 = context;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0201000_29(MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter, int i, RecyclerView.ViewHolder viewHolder, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = myStickerRecyclerViewAdapter;
        this.i2 = i;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0201000_29(IMStickerRecyclerViewContainer iMStickerRecyclerViewContainer, IMStickerRecyclerViewContainer.IMStickerRecyclerViewAdapter iMStickerRecyclerViewAdapter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = iMStickerRecyclerViewContainer;
        this.l1 = iMStickerRecyclerViewAdapter;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0201000_29(IMStickerListView iMStickerListView, IMStickerListView.IMStickerRecyclerViewAdapter iMStickerRecyclerViewAdapter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = iMStickerListView;
        this.l1 = iMStickerRecyclerViewAdapter;
        this.i2 = i;
    }
}
