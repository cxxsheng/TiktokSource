package com.ss.android.ugc.aweme.search.voice.viewmodel;

import O.O;
import X.C0Z1B;
import X.C1167210gN2;
import X.C1168060gOP;
import X.C1170050gRc;
import X.C1172740gVx;
import X.C1172820gW5;
import X.C1172840gW7;
import X.C1172920gWF;
import X.C367001Nx;
import X.InterfaceC1173250gWm;
import Y.AConsumerS113S0100000_26;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.search.abtest.experiment.VoiceSearchExperiment;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.voice.constant.TouchModeEnum;
import com.ss.android.ugc.aweme.search.voice.constant.VosSignalEnum;
import com.ss.android.ugc.aweme.search.voice.model.VoiceSearchInitData;
import com.ss.android.ugc.aweme.search.voice.model.VoiceSearchInitResponse;
import com.ss.android.ugc.aweme.search.voice.model.VoiceSearchSugWord;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class VosViewModel extends ViewModel {
    public static final /* synthetic */ int I = 0;
    public int d;
    public int i;
    public int j;
    public String k;
    public C1172820gW5 l;

    /* renamed from: m, reason: collision with root package name */
    public String f12221m;
    public String n;
    public boolean o;
    public boolean p;
    public String q;
    public SearchResultParam r;
    public TouchModeEnum s;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(966));
    public String b = "";
    public String c = "";
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1126));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1125));
    public String g = "";
    public String h = "";

    /* renamed from: t, reason: collision with root package name */
    public final NextLiveData<Boolean> f12222t = new NextLiveData<>();
    public final NextLiveData<Boolean> u = new NextLiveData<>();
    public final NextLiveData<InterfaceC1173250gWm> v = new NextLiveData<>();
    public final NextLiveData<VosSignalEnum> w = new NextLiveData<>();
    public final NextLiveData<VosSignalEnum> x = new NextLiveData<>();
    public final NextLiveData<String> y = new NextLiveData<>();
    public final NextLiveData<byte[]> z = new NextLiveData<>();
    public final NextLiveData<Boolean> A = new NextLiveData<>();
    public final NextLiveData<Boolean> B = new NextLiveData<>();
    public final NextLiveData<C1172740gVx> C = new NextLiveData<>();
    public final NextLiveData<C1172740gVx> D = new NextLiveData<>();
    public final NextLiveData<Boolean> E = new NextLiveData<>();
    public final NextLiveData<Boolean> F = new NextLiveData<>();
    public String G = "";
    public final List<Disposable> H = new ArrayList();

    public final VoiceSearchExperiment.Config Zk1() {
        return (VoiceSearchExperiment.Config) this.a.getValue();
    }

    public final boolean dl1() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    public final String bl1() {
        int i;
        TouchModeEnum touchModeEnum = this.s;
        if (touchModeEnum == null) {
            i = -1;
        } else {
            i = C1172840gW7.LIZ[touchModeEnum.ordinal()];
        }
        if (i == 1 || i != 2) {
            return "click";
        }
        return "press";
    }

    public final boolean cl1() {
        String str;
        C1172740gVx value = this.D.getValue();
        if (value != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "search_res_bottom");
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        C1172920gWF.LIZ(this.x, VosSignalEnum.CLEAR);
        Iterator it = ((ArrayList) this.H).iterator();
        while (it.hasNext()) {
            ((Disposable) it.next()).dispose();
        }
        ((ArrayList) this.H).clear();
    }

    public final void Yk1(final String bizType) {
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        String str = SearchApi.LIZ;
        try {
            Disposable disposableSubscribe = Single.fromObservable(SearchApi.LIZ().getVoiceSearchInitParamsObservable(bizType)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS113S0100000_26(new Function1<VoiceSearchInitResponse, Unit>() { // from class: com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel$fetchVoiceSearchSuggestWords$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(VoiceSearchInitResponse voiceSearchInitResponse) {
                    VoiceSearchInitData data;
                    List<VoiceSearchSugWord> words;
                    List<VoiceSearchSugWord> words2;
                    String text;
                    String text2;
                    VoiceSearchInitResponse voiceSearchInitResponse2 = voiceSearchInitResponse;
                    this.this$0.getClass();
                    if (voiceSearchInitResponse2 != null && (data = voiceSearchInitResponse2.getData()) != null && (words = data.getWords()) != null && !words.isEmpty()) {
                        Iterator<T> it = words.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                VoiceSearchSugWord voiceSearchSugWord = (VoiceSearchSugWord) it.next();
                                if (voiceSearchSugWord == null || (text2 = voiceSearchSugWord.getText()) == null || StringsKt__StringsKt.isBlank(text2)) {
                                    break;
                                }
                            } else {
                                VoiceSearchInitData data2 = voiceSearchInitResponse2.getData();
                                if (data2 != null && (words2 = data2.getWords()) != null) {
                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(words2, 10));
                                    for (VoiceSearchSugWord voiceSearchSugWord2 : words2) {
                                        if (voiceSearchSugWord2 == null || (text = voiceSearchSugWord2.getText()) == null) {
                                            text = "";
                                        }
                                        arrayList.add(text);
                                    }
                                    String bizType2 = bizType;
                                    List<String> list = C367001Nx.LIZ;
                                    Intrinsics.checkNotNullParameter(bizType2, "bizType");
                                    if (StringsKt__StringsKt.isBlank(bizType2)) {
                                        Keva repo = Keva.getRepo("search_voice_search");
                                        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
                                        repo.storeStringArray("sug_words", (String[]) arrayList.toArray(new String[0]));
                                    } else {
                                        Keva repo2 = Keva.getRepo("search_voice_search");
                                        Intrinsics.checkNotNullExpressionValue(repo2, "getRepo(...)");
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("sug_words_");
                                        sb.append(bizType2);
                                        repo2.storeStringArray(StringBuilderCache.release(sb), (String[]) arrayList.toArray(new String[0]));
                                    }
                                }
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 52), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 668), 52));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            ((ArrayList) this.H).add(disposableSubscribe);
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.SearchApi", "getVoiceSearchInitParamsObservable", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void el1(com.ss.android.ugc.aweme.search.voice.constant.TouchModeEnum r9) {
        /*
            r8 = this;
            r8.s = r9
            if (r9 != 0) goto L67
            r1 = -1
        L5:
            r0 = 1
            java.lang.String r6 = "user_profile"
            java.lang.String r5 = "history"
            java.lang.String r4 = "commodity_center"
            java.lang.String r3 = "experience_search"
            java.lang.String r2 = "life_mall_search"
            java.lang.String r7 = "bizType"
            if (r1 == r0) goto L70
            r0 = 2
            if (r1 != r0) goto L39
            java.lang.String r1 = r8.b
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r7)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.VoiceSearchPressAppkeyExperiment.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L37
        L2e:
            int r0 = r1.hashCode()
            switch(r0) {
                case -1207922320: goto L3a;
                case -845513187: goto L43;
                case 886289831: goto L4c;
                case 926934164: goto L55;
                case 1216225589: goto L5e;
                default: goto L35;
            }
        L35:
            java.lang.String r0 = "KDZjvSQBDy"
        L37:
            r8.g = r0
        L39:
            return
        L3a:
            boolean r0 = r1.equals(r2)
            if (r0 == 0) goto L35
            java.lang.String r0 = "pOXDanlvso"
            goto L37
        L43:
            boolean r0 = r1.equals(r3)
            if (r0 == 0) goto L35
            java.lang.String r0 = "wvzYUoqfhR"
            goto L37
        L4c:
            boolean r0 = r1.equals(r4)
            if (r0 == 0) goto L35
            java.lang.String r0 = "RLnHEhvmYR"
            goto L37
        L55:
            boolean r0 = r1.equals(r5)
            if (r0 == 0) goto L35
            java.lang.String r0 = "YZdCFCUAqO"
            goto L37
        L5e:
            boolean r0 = r1.equals(r6)
            if (r0 == 0) goto L35
            java.lang.String r0 = "HlYtGVMsFW"
            goto L37
        L67:
            int[] r1 = X.C1172840gW7.LIZ
            int r0 = r9.ordinal()
            r1 = r1[r0]
            goto L5
        L70:
            java.lang.String r1 = r8.b
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r7)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.VoiceSearchClickAppkeyExperiment.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L87
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L90
        L87:
            int r0 = r1.hashCode()
            switch(r0) {
                case -1207922320: goto L93;
                case -845513187: goto L9c;
                case 886289831: goto La5;
                case 926934164: goto Lae;
                case 1216225589: goto Lb7;
                default: goto L8e;
            }
        L8e:
            java.lang.String r0 = "lEzupAApvl"
        L90:
            r8.g = r0
            return
        L93:
            boolean r0 = r1.equals(r2)
            if (r0 == 0) goto L8e
            java.lang.String r0 = "vbaVsdavZd"
            goto L90
        L9c:
            boolean r0 = r1.equals(r3)
            if (r0 == 0) goto L8e
            java.lang.String r0 = "vPuganiVGd"
            goto L90
        La5:
            boolean r0 = r1.equals(r4)
            if (r0 == 0) goto L8e
            java.lang.String r0 = "LjHWQvBMqi"
            goto L90
        Lae:
            boolean r0 = r1.equals(r5)
            if (r0 == 0) goto L8e
            java.lang.String r0 = "WPqlWMSVtk"
            goto L90
        Lb7:
            boolean r0 = r1.equals(r6)
            if (r0 == 0) goto L8e
            java.lang.String r0 = "EvmPKjjBrI"
            goto L90
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel.el1(com.ss.android.ugc.aweme.search.voice.constant.TouchModeEnum):void");
    }

    public final JSONArray al1(SearchEnterParam searchEnterParam) throws JSONException {
        boolean z;
        List<String> arrayList;
        String authorId;
        String name;
        Integer numLIZJ;
        JSONArray jSONArray = null;
        if (searchEnterParam != null) {
            VoiceSearchExperiment.Config configZk1 = Zk1();
            int iIntValue = 1;
            if (configZk1 != null && configZk1.getEnablePenetrateHistoryWords()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                IntermediateSettingsHistory intermediateSettingsHistoryLJIIIZ = C1168060gOP.LIZIZ(searchEnterParam).LJIIIZ();
                ISearchHistoryManager iSearchHistoryManagerLJ = SearchHistoryManager.LJ(searchEnterParam);
                if (intermediateSettingsHistoryLJIIIZ != null && (numLIZJ = intermediateSettingsHistoryLJIIIZ.LIZJ()) != null) {
                    iIntValue = numLIZJ.intValue();
                }
                if (intermediateSettingsHistoryLJIIIZ == null || (arrayList = intermediateSettingsHistoryLJIIIZ.LIZ()) == null) {
                    arrayList = new ArrayList<>();
                }
                boolean zAreEqual = Intrinsics.areEqual(this.b, "user_profile");
                Intrinsics.checkNotNull(iSearchHistoryManagerLJ);
                if (!zAreEqual || (authorId = searchEnterParam.getAuthorId()) == null) {
                    authorId = "";
                }
                JSONArray jSONArrayLIZJ = C1167210gN2.LIZJ(iSearchHistoryManagerLJ, authorId, Integer.valueOf(iIntValue), null, null, arrayList, searchEnterParam, false, false);
                if (jSONArrayLIZJ.length() > 0) {
                    try {
                        Object objOpt = jSONArrayLIZJ.opt(0);
                        if (objOpt instanceof String) {
                            JSONArray jSONArray2 = new JSONArray();
                            int length = jSONArrayLIZJ.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.putOpt("text", jSONArrayLIZJ.opt(i));
                                jSONObject.putOpt("create_time", 0);
                                jSONArray2.put(jSONObject.put("class", ""));
                            }
                            jSONArray = jSONArray2;
                        } else if (objOpt instanceof JSONObject) {
                            final JSONArray jSONArray3 = new JSONArray();
                            C0Z1B.LIZ(jSONArrayLIZJ, new Function1<JSONObject, Unit>() { // from class: com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel$getHistoryArray$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject2) throws JSONException {
                                    JSONObject it = jSONObject2;
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    JSONArray jSONArray4 = jSONArray3;
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.putOpt("text", it.optString("word"));
                                    jSONObject3.putOpt("create_time", Long.valueOf(it.optLong("timeStamp")));
                                    jSONArray4.put(jSONObject3.putOpt("class", it.optString("type")));
                                    return Unit.INSTANCE;
                                }
                            });
                            jSONArray = jSONArray3;
                        } else {
                            if (objOpt == null) {
                                name = null;
                            } else {
                                name = objOpt.getClass().getName();
                            }
                            C1170050gRc.LIZIZ(O.C("parse history words error, type is ", name), null);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.voi.vie1.vos", "ghisar", "java/lang/Exception", ProfileManager.VERSION);
                        C1170050gRc.LIZIZ("getHistoryArray fail", e);
                    }
                }
                if (jSONArray != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    String bizType = this.b;
                    int length2 = jSONArray.length();
                    Intrinsics.checkNotNullParameter(bizType, "bizType");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("biz_type", bizType);
                    eventMapBuilderNewBuilder.appendParam("history_count", length2);
                    eventMapBuilderNewBuilder.appendParam("cost", jCurrentTimeMillis2 - jCurrentTimeMillis);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("voice_read_history", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "onVosHistoryReady", "(Ljava/lang/String;IJ)V", "0");
                }
            }
        }
        return jSONArray;
    }
}
