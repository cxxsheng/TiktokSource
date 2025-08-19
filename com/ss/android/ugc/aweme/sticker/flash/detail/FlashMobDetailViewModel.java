package com.ss.android.ugc.aweme.sticker.flash.detail;

import X.AbstractC1335630kkg;
import X.C1302020jsT;
import X.C1335660kkj;
import X.C1335680kkl;
import X.C1335700kkn;
import X.C1337950koQ;
import X.C1338210koq;
import X.InterfaceC1335740kkr;
import X.InterfaceC2325308x6;
import Y.AConsumerS115S0100000_28;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailDefaultPresenter$updateFlashStructAndShowUI$1$1;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobAwemeShowInfo;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailApi;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailResponse;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem;
import com.ss.android.ugc.aweme.setting.FlashMobDefaultFullScreenPage;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.flash.gather.FlashMobGatherTitleApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class FlashMobDetailViewModel extends ViewModel implements InterfaceC1335740kkr {
    public final FlashMobDetailApi a;
    public long b;
    public String c;
    public String d;
    public String e;
    public int f;
    public final Lazy g;
    public final Lazy h;
    public boolean i;
    public boolean j;
    public Aweme k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12761m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    public final MutableLiveData<List<FlashMobItem>> Yk1() {
        return (MutableLiveData) this.h.getValue();
    }

    public final MutableLiveData<AbstractC1335630kkg> al1() {
        return (MutableLiveData) this.g.getValue();
    }

    public FlashMobDetailViewModel() {
        FlashMobDetailApi.LIZ.getClass();
        this.a = C1302020jsT.LIZ();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(522));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(938));
        this.f12761m = LazyKt__LazyJVMKt.lazy((FlashMobDetailViewModel$hotListData$2) new Function0<MutableLiveData<List<String>>>() { // from class: com.ss.android.ugc.aweme.sticker.flash.detail.FlashMobDetailViewModel$hotListData$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ MutableLiveData<List<String>> invoke() {
                MutableLiveData<List<String>> mutableLiveData = new MutableLiveData<>();
                mutableLiveData.setValue(new ArrayList());
                return mutableLiveData;
            }
        });
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(873));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(939));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(521));
    }

    public final void dl1(CompositeDisposable compositeDisposable) {
        String str = this.l;
        if (str != null && str.length() != 0) {
            String str2 = this.l;
            Intrinsics.checkNotNull(str2);
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            al1().setValue(C1335680kkl.LIZ);
            Disposable disposableSubscribe = this.a.getAwemeByIds(listSplit$default.toString(), 202).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(this, (FlashMobDetailViewModel) listSplit$default, (List<String>) 70), 95), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 371), 95));
            if (compositeDisposable != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        }
    }

    public final void el1(FlashMobDetailResponse flashMobDetailResponse) {
        String showId;
        String strRelease;
        FlashMobAwemeShowInfo showInfo;
        String aid;
        String showId2;
        String strRelease2;
        String aid2;
        ToolsLogUtil.d(C1337950koQ.LIZIZ, "setResponse start");
        if (flashMobDetailResponse.getHasMore()) {
            al1().setValue(C1335660kkj.LIZ);
        } else {
            al1().setValue(C1335700kkn.LIZ);
        }
        List<String> hotList = flashMobDetailResponse.getHotList();
        if (hotList != null) {
            List arrayList = (List) ((LiveData) this.f12761m.getValue()).getValue();
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(hotList);
                ((LiveData) this.f12761m.getValue()).setValue(arrayList);
            }
        }
        String joinFlashMobSchema = flashMobDetailResponse.getJoinFlashMobSchema();
        if (joinFlashMobSchema != null) {
            ((LiveData) this.n.getValue()).setValue(joinFlashMobSchema);
        }
        List<C1338210koq> interestListData = flashMobDetailResponse.getInterestListData();
        if (interestListData != null) {
            List arrayList2 = (List) ((LiveData) this.o.getValue()).getValue();
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(interestListData);
                ((LiveData) this.o.getValue()).setValue(arrayList2);
            }
        }
        List<FlashMobItem> value = Yk1().getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        if (this.i && !this.j) {
            Aweme aweme = this.k;
            if (aweme != null) {
                value.add(0, new FlashMobItem(1, aweme, null));
            }
            this.j = true;
        }
        List<FlashMobItem> flashMobList = flashMobDetailResponse.getFlashMobList();
        if (flashMobList != null) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            for (FlashMobItem flashMobItem : value) {
                if (flashMobItem.getAweme() != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(1);
                    sb.append('_');
                    Aweme aweme2 = flashMobItem.getAweme();
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    sb.append(aid2);
                    strRelease2 = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(2);
                    sb2.append('_');
                    FlashMobAwemeShowInfo showInfo2 = flashMobItem.getShowInfo();
                    if (showInfo2 != null) {
                        showId2 = showInfo2.getShowId();
                    } else {
                        showId2 = null;
                    }
                    sb2.append(showId2);
                    strRelease2 = StringBuilderCache.release(sb2);
                }
                arrayList3.add(strRelease2);
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : flashMobList) {
                FlashMobItem flashMobItem2 = (FlashMobItem) obj;
                if (flashMobItem2 != null && flashMobItem2.getAweme() != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(1);
                    sb3.append('_');
                    Aweme aweme3 = flashMobItem2.getAweme();
                    if (aweme3 != null) {
                        aid = aweme3.getAid();
                    } else {
                        aid = null;
                    }
                    sb3.append(aid);
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(2);
                    sb4.append('_');
                    if (flashMobItem2 != null && (showInfo = flashMobItem2.getShowInfo()) != null) {
                        showId = showInfo.getShowId();
                    } else {
                        showId = null;
                    }
                    sb4.append(showId);
                    strRelease = StringBuilderCache.release(sb4);
                }
                if (!arrayList3.contains(strRelease)) {
                    arrayList4.add(obj);
                }
            }
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList4);
            C1337950koQ c1337950koQ = C1337950koQ.LIZIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("response.flashMobList filter | origin(");
            sb5.append(flashMobList.size());
            sb5.append(") -> target(");
            sb5.append(listFilterNotNull.size());
            sb5.append(')');
            ToolsLogUtil.d(c1337950koQ, StringBuilderCache.release(sb5));
            if ((!listFilterNotNull.isEmpty()) || Intrinsics.areEqual(al1().getValue(), C1335700kkn.LIZ)) {
                MutableLiveData<List<FlashMobItem>> mutableLiveDataYk1 = Yk1();
                value.addAll(listFilterNotNull);
                mutableLiveDataYk1.setValue(value);
            }
        }
        this.b = flashMobDetailResponse.getCursor();
        ToolsLogUtil.d(C1337950koQ.LIZIZ, "setResponse end");
    }

    public final void bl1(final CompositeDisposable compositeDisposable, final boolean z, final boolean z2) {
        String str;
        int intValue;
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0kko
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.bl1(compositeDisposable, z, z2);
                }
            });
            return;
        }
        String str2 = this.c;
        if ((str2 == null || StringsKt__StringsKt.isBlank(str2)) && !this.i && (((str = this.l) == null || str.length() == 0) && this.f == 0)) {
            al1().setValue(C1335700kkn.LIZ);
            return;
        }
        AbstractC1335630kkg value = al1().getValue();
        C1335680kkl c1335680kkl = C1335680kkl.LIZ;
        if (!Intrinsics.areEqual(value, c1335680kkl) && !Intrinsics.areEqual(al1().getValue(), C1335700kkn.LIZ)) {
            al1().setValue(c1335680kkl);
            FlashMobDetailApi flashMobDetailApi = this.a;
            String str3 = this.c;
            String str4 = this.d;
            String str5 = this.e;
            long j = this.b;
            if (FlashMobDefaultFullScreenPage.enable()) {
                intValue = ABManager.getInstance().getIntValue(true, "flash_mob_panel_load_count_full_page", 31744, 12);
            } else {
                intValue = ABManager.getInstance().getIntValue(true, "flash_mob_panel_load_count", 31744, 9);
            }
            Disposable disposableSubscribe = flashMobDetailApi.getFlashMobDetail(str3, str4, str5, j, intValue, 0, z ? 1 : 0, this.f, ABManager.getInstance().getBooleanValue(true, "flash_mob_support_collection", 31744, false)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 367), 95), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 368), 95));
            if (compositeDisposable != null) {
                compositeDisposable.add(disposableSubscribe);
            }
            Disposable disposableSubscribe2 = RxExtKt.LIZ(this.a.checkCollectStatus(this.c)).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 369), 95), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 370), 95));
            if (compositeDisposable != null) {
                compositeDisposable.add(disposableSubscribe2);
            }
        }
    }

    public static void Zk1(CompositeDisposable compositeDisposable, String title, String str, FlashMobDetailDefaultPresenter$updateFlashStructAndShowUI$1$1 listener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(listener, "listener");
        compositeDisposable.add(((FlashMobGatherTitleApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FlashMobGatherTitleApi.class)).getSameFlashMobInfoStruct(title, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(listener, 366), 95), new AConsumerS115S0100000_28((Function1) new ALambdaS888S0100000_4((InterfaceC2325308x6) listener, 707), 95)));
    }
}
