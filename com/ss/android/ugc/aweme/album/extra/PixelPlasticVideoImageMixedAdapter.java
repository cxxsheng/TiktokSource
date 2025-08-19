package com.ss.android.ugc.aweme.album.extra;

import X.C0GFA;
import X.C0GHO;
import X.C0GOI;
import X.C0GOK;
import X.C0QZ8;
import X.C1386130m48;
import X.C1880570yvc;
import X.C1880610yvg;
import X.C1880650yvk;
import X.C417570GIu;
import X.C674930QSq;
import X.C676230QXq;
import X.InterfaceC1386040m3z;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.album.extra.PixelPlasticVideoImageMixedAdapter;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateSupportLivePhoto;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes9.dex */
public final class PixelPlasticVideoImageMixedAdapter extends CutSameVideoImageMixedAdapter {
    public final Activity n;
    public final Function1<Integer, View> o;
    public final Function1<Integer, Unit> p;
    public final LifecycleOwner q;
    public final AvAlbumModel r;
    public final Keva s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1386040m3z f8564t;
    public AiPortraitModelListResponse u;
    public final Lazy v;

    public final String LLLZI() {
        return (String) this.v.getValue();
    }

    @Override // com.ss.android.ugc.aweme.album.extra.CutSameVideoImageMixedAdapter, com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final CutSameVideoImageExtraData LLLLLLL() {
        CutSameVideoImageExtraData cutSameVideoImageExtraData = (CutSameVideoImageExtraData) CollectionsKt___CollectionsKt.getOrNull(this.f8563m, this.i);
        if (cutSameVideoImageExtraData == null) {
            return super.LLLLLLL();
        }
        return cutSameVideoImageExtraData;
    }

    @Override // com.ss.android.ugc.aweme.album.extra.CutSameVideoImageMixedAdapter, com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final int LLLLLLJ() {
        int iIntValue;
        int size = this.e.size();
        if (size == 0) {
            return -1;
        }
        Integer numValueOf = Integer.valueOf(this.i);
        int iIntValue2 = numValueOf.intValue();
        if (iIntValue2 >= 0 && iIntValue2 < size) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        for (int i = 0; i < size; i++) {
            int i2 = (iIntValue + i) % size;
            if (LLLZIIL(this.e.get(i2))) {
                return i2;
            }
        }
        return -1;
    }

    public final int LLLZLL() {
        C1880610yvg c1880610yvgLIZLLL;
        ArrayList<C1880570yvc> arrayList;
        C1880610yvg c1880610yvgLIZLLL2;
        ArrayList<C1880570yvc> arrayList2;
        if (EnableTarotV2.LIZ()) {
            TarotV2 tarotV2LIZLLL = C0QZ8.LIZLLL(LLLZI());
            if (tarotV2LIZLLL != null && (c1880610yvgLIZLLL2 = tarotV2LIZLLL.LIZLLL()) != null && (arrayList2 = c1880610yvgLIZLLL2.LIZ) != null) {
                return CollectionsKt__CollectionsKt.getLastIndex(arrayList2);
            }
            return 0;
        }
        Tarot tarotLIZLLL = C676230QXq.LIZLLL(LLLZI());
        if (tarotLIZLLL != null && (c1880610yvgLIZLLL = tarotLIZLLL.LIZLLL()) != null && (arrayList = c1880610yvgLIZLLL.LIZ) != null) {
            return CollectionsKt__CollectionsKt.getLastIndex(arrayList);
        }
        return 0;
    }

    public static boolean LLLZIIL(MyMediaModel myMediaModel) {
        if (!VideoImageMixedBaseAdapter.LLLLLLLLLL(myMediaModel) || (myMediaModel != null && myMediaModel.getType() == 7)) {
            return false;
        }
        return true;
    }

    public final void LLLZIL(AiPortraitModelStruct aiPortraitModelStruct) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.q), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PixelPlasticVideoImageMixedAdapter$mapPortraitSlotsToModel$1(aiPortraitModelStruct, this, null), 2, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        AiPortraitModelListResponse aiPortraitModelListResponse;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C0GOI) {
            CreativeMonitorExperiment.LJII("album_role_change", new ALambdaS900S0100000_16(this, 115));
            LLLZIL(((C0GOI) event).LIZIZ);
        } else {
            if (!(event instanceof C417570GIu) || (aiPortraitModelListResponse = ((C417570GIu) event).LIZIZ) == null) {
                return;
            }
            this.u = aiPortraitModelListResponse;
            LLLZIL(C0GHO.LJ(aiPortraitModelListResponse));
        }
    }

    @Override // com.ss.android.ugc.aweme.album.extra.CutSameVideoImageMixedAdapter, com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final void LLLLLL(MyMediaModel myMediaModel) {
        if (myMediaModel == null) {
            return;
        }
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(this.e.get(i).getFileLocalUriPath(), myMediaModel.getFileLocalUriPath()) && TextUtils.equals(this.e.get(i).LIZIZ(), myMediaModel.LIZIZ())) {
                if (i >= 0) {
                    ArrayList<MyMediaModel> arrayList = this.e;
                    if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
                        this.i = i;
                    } else {
                        Iterator<MyMediaModel> it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (LLLZIIL(it.next())) {
                                break;
                            }
                        }
                        this.i = i;
                    }
                    this.e.remove(myMediaModel);
                    this.e.add(i, CutSameVideoImageMixedAdapter.LLLLZI());
                    notifyItemChanged(i);
                    return;
                }
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.album.extra.CutSameVideoImageMixedAdapter, com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final void LLLLIL(MyMediaModel mediaModel) {
        View viewInvoke;
        Activity activity;
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        int size = this.e.size();
        int i = this.i;
        if (i >= 0 && i < size) {
            LLLZL(LLLZLL(), i);
            this.e.remove(this.i);
            this.e.add(this.i, mediaModel);
            int i2 = this.i;
            mediaModel.c = i2;
            if (!this.s.getBoolean("pixel_plastic_tips_key", false) && (viewInvoke = this.o.invoke(Integer.valueOf(i2))) != null && (activity = this.n) != null) {
                if (this.f8564t == null) {
                    C1386130m48 c1386130m48 = new C1386130m48();
                    c1386130m48.LIZ.LJIIL = "点击可编辑素材";
                    c1386130m48.LIZ(-1);
                    c1386130m48.LIZIZ(ViewCompat.MEASURED_STATE_MASK);
                    c1386130m48.LIZ.LIZIZ = PageSessionHandleDelay.DEFAULT;
                    this.f8564t = CreativeStylePopoverFactory.LIZ(activity, 1610, c1386130m48);
                }
                this.s.storeBoolean("pixel_plastic_tips_key", true);
                InterfaceC1386040m3z interfaceC1386040m3z = this.f8564t;
                if (interfaceC1386040m3z != null) {
                    interfaceC1386040m3z.LJII(viewInvoke, 48, false, 0.0f, 32, 5);
                }
            }
            notifyItemChanged(this.i);
            this.i = LLLLLLJ();
            LLLLZLLIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.album.extra.CutSameVideoImageMixedAdapter, com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final void LLLLLLLZIL(ArrayList<CutSameVideoImageExtraData> arrayList) {
        Object orNull;
        super.LLLLLLLZIL(arrayList);
        ArrayList<CutSameVideoImageExtraData> arrayList2 = this.f8563m;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator<CutSameVideoImageExtraData> it = arrayList2.iterator();
        int i = 0;
        while (it.hasNext()) {
            CutSameVideoImageExtraData next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (next.e) {
                orNull = LLLLZLLLI(null, "", i);
            } else {
                orNull = CollectionsKt___CollectionsKt.getOrNull(this.e, i);
                if (orNull == null) {
                    orNull = CutSameVideoImageMixedAdapter.LLLLZI();
                }
            }
            arrayList3.add(orNull);
            i = i2;
        }
        this.e.clear();
        this.e.addAll(arrayList3);
        this.i = LLLLLLJ();
        notifyDataSetChanged();
        ArrayList<CutSameVideoImageExtraData> arrayList4 = this.f8563m;
        if ((arrayList4 instanceof Collection) && arrayList4.isEmpty()) {
            return;
        }
        Iterator<CutSameVideoImageExtraData> it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            if (it2.next().e) {
                AiPortraitModelListResponse aiPortraitModelListResponse = this.u;
                if (aiPortraitModelListResponse != null) {
                    LLLZIL(C0GHO.LJ(aiPortraitModelListResponse));
                    return;
                } else {
                    IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationService().loadLoraMultiPortraitDataList("MvChoosePhotoScene", new C0GFA() { // from class: X.0QSv
                        @Override // X.C0GFA
                        public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
                        }

                        @Override // X.C0GFA
                        public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse2) {
                        }

                        @Override // X.C0GFA
                        public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse2) {
                        }

                        @Override // X.C0GFA
                        public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            PixelPlasticVideoImageMixedAdapter pixelPlasticVideoImageMixedAdapter = this.LIZ;
                            pixelPlasticVideoImageMixedAdapter.u = data;
                            pixelPlasticVideoImageMixedAdapter.getClass();
                            pixelPlasticVideoImageMixedAdapter.LLLZIL(C0GHO.LJ(data));
                        }
                    });
                    return;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.album.extra.CutSameVideoImageMixedAdapter, com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new C674930QSq(this, viewGroup);
    }

    public final void LLLZL(int i, int i2) {
        if (EnableTarotV2.LIZ()) {
            TarotV2 tarotV2LIZLLL = C0QZ8.LIZLLL(LLLZI());
            if (tarotV2LIZLLL != null) {
                ((C1880650yvk) tarotV2LIZLLL.LJIIIIZZ.getValue()).LJFF(i, RangesKt___RangesKt.coerceAtMost(i2, LLLZLL()));
                return;
            }
            return;
        }
        Tarot tarotLIZLLL = C676230QXq.LIZLLL(LLLZI());
        if (tarotLIZLLL == null) {
            return;
        }
        ((C1880650yvk) tarotLIZLLL.LJII.getValue()).LJFF(i, RangesKt___RangesKt.coerceAtMost(i2, LLLZLL()));
    }

    @Override // com.ss.android.ugc.aweme.album.extra.CutSameVideoImageMixedAdapter
    public final void LLLLZLL(int i, int i2) {
        int i3;
        ArrayList<MyMediaModel> arrayList = this.e;
        int i4 = 0;
        List listTake = CollectionsKt___CollectionsKt.take(arrayList, RangesKt___RangesKt.coerceIn(i, 0, arrayList.size()));
        if ((listTake instanceof Collection) && listTake.isEmpty()) {
            i3 = 0;
        } else {
            Iterator it = listTake.iterator();
            i3 = 0;
            while (it.hasNext()) {
                if ((!VideoImageMixedBaseAdapter.LLLLLLLLLL((MyMediaModel) it.next())) && (i3 = i3 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        ArrayList<MyMediaModel> arrayList2 = this.e;
        Iterable<IndexedValue> iterableWithIndex = CollectionsKt___CollectionsKt.withIndex(CollectionsKt___CollectionsKt.take(arrayList2, RangesKt___RangesKt.coerceIn(i2, 0, arrayList2.size())));
        if (!(iterableWithIndex instanceof Collection) || !((Collection) iterableWithIndex).isEmpty()) {
            i4 = 0;
            for (IndexedValue indexedValue : iterableWithIndex) {
                int index = indexedValue.getIndex();
                if (!VideoImageMixedBaseAdapter.LLLLLLLLLL((MyMediaModel) indexedValue.getValue()) && index != i && (i4 = i4 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        LLLZL(i3, i4);
        super.LLLLZLL(i, i2);
    }

    public static MyMediaModel LLLLZLLLI(AiPortraitModelStruct aiPortraitModelStruct, String str, int i) {
        MyMediaModel myMediaModel = new MyMediaModel(System.currentTimeMillis());
        myMediaModel.setType(7);
        myMediaModel.setSubtype(7);
        myMediaModel.setFileLocalUriPath(str);
        myMediaModel.setThumbnail(str);
        myMediaModel.c = i;
        myMediaModel.A = aiPortraitModelStruct;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        myMediaModel.h = str;
        return myMediaModel;
    }

    @Override // com.ss.android.ugc.aweme.album.extra.CutSameVideoImageMixedAdapter, com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final void LLLLLIL(int i, MyMediaModel mediaModel, VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder holder) {
        boolean zBooleanValue;
        C674930QSq c674930QSq;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        super.LLLLLIL(i, mediaModel, holder);
        if (EnableGenericTemplateSupportLivePhoto.LIZ()) {
            Boolean bool = mediaModel.d;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else if (mediaModel.y != LivePhotoMode.STATIC) {
                zBooleanValue = true;
            } else {
                zBooleanValue = false;
            }
            if ((holder instanceof C674930QSq) && (c674930QSq = (C674930QSq) holder) != null) {
                c674930QSq.m2(mediaModel.isLivePhotoType(), zBooleanValue);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x008b, code lost:
    
        r8 = r10;
        r11 = r3;
        r3 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:40:0x0105, B:15:0x0063], limit reached: 53 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0156 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0100 -> B:11:0x004b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LLLZ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r17, java.lang.String r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.extra.PixelPlasticVideoImageMixedAdapter.LLLZ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PixelPlasticVideoImageMixedAdapter(String str, Activity activity, Function1<? super Integer, ? extends View> view, Function1<? super Integer, Unit> notifyRefreshView, Bundle bundle, LifecycleOwner lifecycleOwner, AvAlbumModel avAlbumModel) {
        AiPortraitModelListResponse aiPortraitModelListResponse;
        super(str);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(notifyRefreshView, "notifyRefreshView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.n = activity;
        this.o = view;
        this.p = notifyRefreshView;
        this.q = lifecycleOwner;
        this.r = avAlbumModel;
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("pixel_plastic_tips_repo", 1);
        EventBus.getDefault().register(this);
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0L3i
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    EventBus.getDefault().unregister(this);
                }
            }
        });
        if (bundle != null) {
            aiPortraitModelListResponse = (AiPortraitModelListResponse) bundle.getParcelable("ai_creation_multi_lora_portrait_data");
        } else {
            aiPortraitModelListResponse = null;
        }
        this.u = aiPortraitModelListResponse;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 179));
    }
}
