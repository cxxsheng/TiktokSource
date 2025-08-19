package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.AbstractC1371870lh8;
import X.C0LWQ;
import X.C1374010lka;
import X.C278450Aoy;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.C705340Rer;
import X.C724810SOm;
import X.C727670SZm;
import X.InterfaceC1371980lhJ;
import X.InterfaceC1374030lkc;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import Y.AContinuationS677S0100000_29;
import Y.AObjectS287S0100000_17;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.objectcontainer.TypeToken;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitlesTemplateData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.Highlight;
import com.ss.android.ugc.aweme.shortvideo.subtitle.HighlightResponse;
import com.ss.android.ugc.aweme.shortvideo.subtitle.LanguageData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.QueryAudioResponse;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubmitAudioBody;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleApi;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleMobExtKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.Utterance;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.subtitle.MiniDraftModel;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SlotsType;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$requestAnotherSubtitle$4$1;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes24.dex */
public final class SubtitleRecognitionComponent extends LogicComponent<InterfaceC1371980lhJ> implements InterfaceC1371980lhJ, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] H;
    public final CompositeDisposable A;
    public String B;
    public boolean C;
    public Job D;
    public Job E;
    public final ALSComponentFirstFrameMonitor$MonitorScene F;
    public final String G;
    public final ObjectContainer a;
    public final C705340Rer<C727670SZm> b;
    public final SubtitleRecognitionComponent c;
    public final C680150QfK d;
    public final C680150QfK e;
    public SlotsType f;
    public ConcurrentHashMap<SlotsType, LanguageData> g;
    public ConcurrentHashMap<C1374010lka, SubmitAudioBody> h;
    public ConcurrentHashMap<C1374010lka, ArrayList<UtteranceWithWords>> i;
    public HighlightResponse j;
    public ArrayList<FrameFaceResult> k;
    public ConcurrentHashMap<String, MiniDraftModel> l;

    /* renamed from: m, reason: collision with root package name */
    public SlotsType f13521m;
    public ConcurrentHashMap<SlotsType, LanguageData> n;
    public ConcurrentHashMap<C1374010lka, SubmitAudioBody> o;
    public ConcurrentHashMap<C1374010lka, ArrayList<UtteranceWithWords>> p;
    public HighlightResponse q;
    public ArrayList<FrameFaceResult> r;
    public ConcurrentHashMap<String, MiniDraftModel> s;

    /* renamed from: t, reason: collision with root package name */
    public SlotsType f13522t;
    public ConcurrentHashMap<SlotsType, LanguageData> u;
    public ConcurrentHashMap<C1374010lka, SubmitAudioBody> v;
    public ConcurrentHashMap<C1374010lka, ArrayList<UtteranceWithWords>> w;
    public HighlightResponse x;
    public ArrayList<FrameFaceResult> y;
    public ConcurrentHashMap<String, MiniDraftModel> z;

    @Override // X.InterfaceC1371980lhJ
    public final ConcurrentHashMap<SlotsType, LanguageData> Ub1() {
        return this.g;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.G;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return this.F;
    }

    @Override // X.InterfaceC1371980lhJ
    public final SlotsType hb1() {
        return this.f;
    }

    public final InfiniWindowsPreviewApi A0() {
        return (InfiniWindowsPreviewApi) this.e.getValue(this, H[1]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, H[0]);
    }

    @Override // X.InterfaceC1371980lhJ
    public final String eN() {
        String originalLanguage;
        LanguageData languageData = this.g.get(this.f);
        if (languageData == null || (originalLanguage = languageData.getOriginalLanguage()) == null) {
            return "mandarin";
        }
        return originalLanguage;
    }

    @Override // X.InterfaceC1371980lhJ
    public final String getLanguage() {
        String currentLanguage;
        LanguageData languageData = this.g.get(this.f);
        if (languageData == null || (currentLanguage = languageData.getCurrentLanguage()) == null) {
            return "mandarin";
        }
        return currentLanguage;
    }

    @Override // X.InterfaceC1371980lhJ
    public final int hf() {
        Iterator<UtteranceWithWords> it = B61().iterator();
        int length = 0;
        while (it.hasNext()) {
            length += it.next().getText().length();
        }
        return length;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (C724810SOm.LIZ()) {
            this.b.observe(this, new AObjectS287S0100000_17(this, 138));
        }
    }

    @Override // X.InterfaceC1371980lhJ
    public final Unit stop() {
        Job job = this.D;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.E;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.A.clear();
        return Unit.INSTANCE;
    }

    public final C1374010lka u0() {
        String currentLanguage;
        SlotsType slotsType = this.f;
        LanguageData languageData = this.g.get(slotsType);
        if (languageData == null || (currentLanguage = languageData.getCurrentLanguage()) == null) {
            currentLanguage = "mandarin";
        }
        return new C1374010lka(slotsType, currentLanguage);
    }

    public final int z0() {
        return ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) getCreationData().getEditorData().getPackData())).getSyntheticData().getTotalPlayDuration();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SubtitleRecognitionComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SubtitleRecognitionComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        H = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC1371980lhJ
    public final ArrayList<UtteranceWithWords> B61() {
        ArrayList<UtteranceWithWords> arrayListNp = np();
        ArrayList arrayList = new ArrayList();
        Iterator<UtteranceWithWords> it = arrayListNp.iterator();
        while (it.hasNext()) {
            UtteranceWithWords next = it.next();
            if (next.getText().length() > 0) {
                arrayList.add(next);
            }
        }
        ArrayList<UtteranceWithWords> arrayList2 = new ArrayList<>();
        CollectionsKt.toCollection(arrayList, arrayList2);
        return arrayList2;
    }

    @Override // X.InterfaceC1371980lhJ
    public final ArrayList K90() {
        String currentLanguage;
        ConcurrentHashMap<C1374010lka, ArrayList<UtteranceWithWords>> concurrentHashMap = this.p;
        SlotsType slotsType = this.f13521m;
        LanguageData languageData = this.n.get(slotsType);
        if (languageData == null || (currentLanguage = languageData.getCurrentLanguage()) == null) {
            currentLanguage = "mandarin";
        }
        ArrayList<UtteranceWithWords> arrayList = concurrentHashMap.get(new C1374010lka(slotsType, currentLanguage));
        if (arrayList == null) {
            return new ArrayList();
        }
        return arrayList;
    }

    @Override // X.InterfaceC1371980lhJ
    public final ArrayList<UtteranceWithWords> np() {
        String text;
        ArrayList<UtteranceWithWords> arrayList = new ArrayList<>();
        ArrayList<UtteranceWithWords> arrayList2 = this.i.get(u0());
        if (arrayList2 != null) {
            Iterator<UtteranceWithWords> it = arrayList2.iterator();
            int i = 0;
            while (it.hasNext()) {
                UtteranceWithWords next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                UtteranceWithWords utteranceWithWords = next;
                if (utteranceWithWords.getVisible()) {
                    if (StringExtKt.isNotNullOrEmpty(utteranceWithWords.getText())) {
                        arrayList.add(utteranceWithWords);
                    } else if (i == 0) {
                        arrayList.add(utteranceWithWords);
                    } else {
                        UtteranceWithWords utteranceWithWords2 = (UtteranceWithWords) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList);
                        if (utteranceWithWords2 != null && (text = utteranceWithWords2.getText()) != null && text.length() == 0) {
                            UtteranceWithWords utteranceWithWords3 = (UtteranceWithWords) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList);
                            if (utteranceWithWords3 != null) {
                                utteranceWithWords3.setEndTime(utteranceWithWords.getEndTime());
                            }
                        } else {
                            arrayList.add(utteranceWithWords);
                        }
                    }
                }
                i = i2;
            }
        }
        arrayList.isEmpty();
        return arrayList;
    }

    @Override // X.InterfaceC1371980lhJ
    public final void Sk0() {
        int i;
        int iZ0 = z0();
        int i2 = iZ0 / 7;
        ArrayList arrayList = new ArrayList();
        int length = "字幕显示在这里".length();
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i3 * i2;
            if (i3 == 6) {
                i = iZ0;
            } else {
                i = (i3 + 1) * i2;
            }
            arrayList.add(new Utterance(i4, i, String.valueOf("字幕显示在这里".charAt(i3))));
        }
        SubmitAudioBody submitAudioBody = new SubmitAudioBody(0, new QueryAudioResponse("temple_template_data", 0, "Success", CollectionsKt__CollectionsKt.arrayListOf(new UtteranceWithWords(0, iZ0, "字幕显示在这里", arrayList, 0, 0, CollectionsKt__CollectionsKt.arrayListOf(new Highlight("在这里", 4, 3)), "temple_template_data", UUID.randomUUID().toString()))), "", Boolean.TRUE, "mandarin");
        SlotsType slotsType = SlotsType.ORIGINAL;
        this.f = slotsType;
        this.g.put(slotsType, new LanguageData("mandarin", "mandarin"));
        this.h.put(u0(), submitAudioBody);
        s0(new ArrayList<>(submitAudioBody.getVideoCaption().getUtterances()));
    }

    @Override // X.InterfaceC1371980lhJ
    public final void os(ArrayList<UtteranceWithWords> subtitles) {
        Intrinsics.checkNotNullParameter(subtitles, "subtitles");
        s0(subtitles);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D0(kotlin.coroutines.Continuation<? super X.AbstractC1371870lh8<kotlin.Unit>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$requestAuthKey$1
            if (r0 == 0) goto L53
            r6 = r8
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$requestAuthKey$1 r6 = (com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$requestAuthKey$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L53
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L33
            if (r0 != r4) goto L61
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            if (r1 != 0) goto L59
            X.0lh9 r2 = new X.0lh9
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "AuthKey is null"
            r1.<init>(r0)
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.RecognitionStage r0 = com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.RecognitionStage.AUTH_KEY
            r2.<init>(r0, r1)
            return r2
        L33:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.shortvideo.UploaderService r1 = new com.ss.android.ugc.aweme.shortvideo.UploaderService
            r0 = 0
            r1.<init>(r0)
            r3 = 0
            com.google.common.util.concurrent.ListenableFuture r2 = r1.LIZLLL(r3)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$requestAuthKey$result$1 r0 = new com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$requestAuthKey$result$1
            r0.<init>(r2, r3)
            r6.label = r4
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)
            if (r1 != r5) goto L22
            return r5
        L53:
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$requestAuthKey$1 r6 = new com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$requestAuthKey$1
            r6.<init>(r7, r8)
            goto L12
        L59:
            X.0lhA r2 = new X.0lhA
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r2.<init>(r0)
            return r2
        L61:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent.D0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC1371980lhJ
    public final void lF(SlotsType slotsType) {
        if (slotsType == null) {
            this.f = SlotsType.ORIGINAL;
            this.g.clear();
            this.h.clear();
            this.i.clear();
            this.j = null;
            this.l.clear();
            return;
        }
        Set<Map.Entry<SlotsType, LanguageData>> setEntrySet = this.g.entrySet();
        final ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(slotsType, 1085);
        setEntrySet.removeIf(new Predicate(aLambdaS913S0100000_29) { // from class: X.0lkd
            public final /* synthetic */ Function1 LIZ;

            {
                Intrinsics.checkNotNullParameter(aLambdaS913S0100000_29, "function");
                this.LIZ = aLambdaS913S0100000_29;
            }

            @Override // java.util.function.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.LIZ.invoke(obj)).booleanValue();
            }
        });
        Set<Map.Entry<C1374010lka, SubmitAudioBody>> setEntrySet2 = this.h.entrySet();
        final ALambdaS913S0100000_29 aLambdaS913S0100000_292 = new ALambdaS913S0100000_29(slotsType, 1086);
        setEntrySet2.removeIf(new Predicate(aLambdaS913S0100000_292) { // from class: X.0lkd
            public final /* synthetic */ Function1 LIZ;

            {
                Intrinsics.checkNotNullParameter(aLambdaS913S0100000_292, "function");
                this.LIZ = aLambdaS913S0100000_292;
            }

            @Override // java.util.function.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.LIZ.invoke(obj)).booleanValue();
            }
        });
        Set<Map.Entry<C1374010lka, ArrayList<UtteranceWithWords>>> setEntrySet3 = this.i.entrySet();
        final ALambdaS913S0100000_29 aLambdaS913S0100000_293 = new ALambdaS913S0100000_29(slotsType, 1087);
        setEntrySet3.removeIf(new Predicate(aLambdaS913S0100000_293) { // from class: X.0lkd
            public final /* synthetic */ Function1 LIZ;

            {
                Intrinsics.checkNotNullParameter(aLambdaS913S0100000_293, "function");
                this.LIZ = aLambdaS913S0100000_293;
            }

            @Override // java.util.function.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.LIZ.invoke(obj)).booleanValue();
            }
        });
    }

    @Override // X.InterfaceC1371980lhJ
    public final void dc0(InfiniSubtitlesTemplateData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        data.setCurrentSlotsType(this.f.name());
        for (Map.Entry<SlotsType, LanguageData> entry : this.g.entrySet()) {
            SlotsType key = entry.getKey();
            data.putLanguageData(key.name(), entry.getValue());
        }
        for (Map.Entry<C1374010lka, SubmitAudioBody> entry2 : this.h.entrySet()) {
            C1374010lka key2 = entry2.getKey();
            data.putSubtitleResult(key2.LIZ.name(), key2.LIZIZ, entry2.getValue());
        }
        for (Map.Entry<C1374010lka, ArrayList<UtteranceWithWords>> entry3 : this.i.entrySet()) {
            C1374010lka key3 = entry3.getKey();
            data.putSubtitleList(key3.LIZ.name(), key3.LIZIZ, entry3.getValue());
        }
        data.setFaceInfo(this.k);
        data.setMiniDraftModelMap(this.l);
    }

    @Override // X.InterfaceC1371980lhJ
    public final void lE0(UtteranceWithWords item) {
        Object next;
        Intrinsics.checkNotNullParameter(item, "item");
        Iterator it = CollectionsKt___CollectionsKt.withIndex(np()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                UtteranceWithWords utteranceWithWords = (UtteranceWithWords) ((IndexedValue) next).getValue();
                if (utteranceWithWords.getStartTime() == item.getStartTime() && utteranceWithWords.getEndTime() == item.getEndTime()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IndexedValue indexedValue = (IndexedValue) next;
        if (indexedValue != null) {
            int index = indexedValue.getIndex();
            ArrayList<UtteranceWithWords> arrayList = this.i.get(u0());
            if (arrayList != null) {
                arrayList.remove(index);
                if (index > 0 && index < arrayList.size()) {
                    UtteranceWithWords utteranceWithWords2 = arrayList.get(index - 1);
                    Intrinsics.checkNotNullExpressionValue(utteranceWithWords2, "get(...)");
                    UtteranceWithWords utteranceWithWords3 = utteranceWithWords2;
                    UtteranceWithWords utteranceWithWords4 = arrayList.get(index);
                    Intrinsics.checkNotNullExpressionValue(utteranceWithWords4, "get(...)");
                    UtteranceWithWords utteranceWithWords5 = utteranceWithWords4;
                    if (utteranceWithWords3.getText().length() == 0 && utteranceWithWords5.getText().length() == 0) {
                        utteranceWithWords3.setEndTime(utteranceWithWords5.getEndTime());
                        arrayList.remove(index);
                    }
                }
            }
        }
    }

    public final ArrayList<UtteranceWithWords> s0(ArrayList<UtteranceWithWords> arrayList) {
        ArrayList<UtteranceWithWords> arrayList2 = new ArrayList<>();
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            UtteranceWithWords utteranceWithWords = arrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(utteranceWithWords, "get(...)");
            UtteranceWithWords utteranceWithWords2 = utteranceWithWords;
            if (i == 0) {
                arrayList2.add(new UtteranceWithWords(0, utteranceWithWords2.getStartTime(), "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
            } else {
                arrayList2.add(new UtteranceWithWords(arrayList.get(i - 1).getEndTime(), utteranceWithWords2.getStartTime(), "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
            }
            arrayList2.add(utteranceWithWords2);
        }
        arrayList2.add(new UtteranceWithWords(((UtteranceWithWords) CollectionsKt___CollectionsKt.last((List) arrayList)).getEndTime(), z0(), "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
        this.i.put(u0(), arrayList2);
        return arrayList2;
    }

    @Override // X.InterfaceC1371980lhJ
    public final void uY0(InfiniSubtitlesTemplateData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String currentSlotsType = data.getCurrentSlotsType();
        if (currentSlotsType == null) {
            currentSlotsType = "ORIGINAL";
        }
        this.f = SlotsType.valueOf(currentSlotsType);
        ConcurrentHashMap<String, LanguageData> slotToLanguage = data.getSlotToLanguage();
        if (slotToLanguage != null) {
            for (Map.Entry<String, LanguageData> entry : slotToLanguage.entrySet()) {
                String key = entry.getKey();
                this.g.put(SlotsType.valueOf(key), entry.getValue());
            }
        }
        if (this.g.isEmpty()) {
            ConcurrentHashMap<SlotsType, LanguageData> concurrentHashMap = this.g;
            SlotsType slotsType = SlotsType.ORIGINAL;
            String currentLanguageOld = data.getCurrentLanguageOld();
            String str = "mandarin";
            if (currentLanguageOld == null) {
                currentLanguageOld = "mandarin";
            }
            String originalLanguageOld = data.getOriginalLanguageOld();
            if (originalLanguageOld != null) {
                str = originalLanguageOld;
            }
            concurrentHashMap.put(slotsType, new LanguageData(currentLanguageOld, str));
        }
        this.h = C278450Aoy.LIZ(data.allUnifiedSubtitleResults("ORIGINAL"));
        this.i = C278450Aoy.LIZ(data.allUnifiedSubtitleLists("ORIGINAL"));
        this.k = data.getFaceInfo();
        this.l = data.getMiniDraftModelMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object E0(kotlin.coroutines.Continuation<? super X.AbstractC1371870lh8<com.ss.android.ugc.aweme.shortvideo.subtitle.HighlightResponse>> r11) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent.E0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC1371980lhJ
    public final void bJ(boolean z) {
        if (z) {
            this.f13521m = this.f;
            ConcurrentHashMap<SlotsType, LanguageData> concurrentHashMap = this.g;
            Type type = new TypeToken<ConcurrentHashMap<SlotsType, LanguageData>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$dumpData$$inlined$deepCopyConcurrentMap$1
            }.getType();
            Intrinsics.checkNotNull(type);
            this.n = (ConcurrentHashMap) C0LWQ.LIZ(concurrentHashMap, type);
            ConcurrentHashMap<C1374010lka, SubmitAudioBody> concurrentHashMap2 = this.h;
            Type type2 = new TypeToken<ConcurrentHashMap<C1374010lka, SubmitAudioBody>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$dumpData$$inlined$deepCopyConcurrentMap$2
            }.getType();
            Intrinsics.checkNotNull(type2);
            this.o = (ConcurrentHashMap) C0LWQ.LIZ(concurrentHashMap2, type2);
            ConcurrentHashMap<C1374010lka, ArrayList<UtteranceWithWords>> concurrentHashMap3 = this.i;
            Type type3 = new TypeToken<ConcurrentHashMap<C1374010lka, ArrayList<UtteranceWithWords>>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$dumpData$$inlined$deepCopyConcurrentMap$3
            }.getType();
            Intrinsics.checkNotNull(type3);
            this.p = (ConcurrentHashMap) C0LWQ.LIZ(concurrentHashMap3, type3);
            HighlightResponse highlightResponse = this.j;
            Type type4 = new TypeToken<HighlightResponse>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$dumpData$$inlined$deepCopy$1
            }.getType();
            Intrinsics.checkNotNull(type4);
            this.q = (HighlightResponse) C0LWQ.LIZ(highlightResponse, type4);
            ArrayList<FrameFaceResult> arrayList = this.k;
            Type type5 = new TypeToken<ArrayList<FrameFaceResult>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$dumpData$$inlined$deepCopy$2
            }.getType();
            Intrinsics.checkNotNull(type5);
            this.r = (ArrayList) C0LWQ.LIZ(arrayList, type5);
            ConcurrentHashMap<String, MiniDraftModel> concurrentHashMap4 = this.l;
            Type type6 = new TypeToken<ConcurrentHashMap<String, MiniDraftModel>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$dumpData$$inlined$deepCopyConcurrentMap$4
            }.getType();
            Intrinsics.checkNotNull(type6);
            this.s = (ConcurrentHashMap) C0LWQ.LIZ(concurrentHashMap4, type6);
        }
        this.f13522t = this.f;
        ConcurrentHashMap<SlotsType, LanguageData> concurrentHashMap5 = this.g;
        Type type7 = new TypeToken<ConcurrentHashMap<SlotsType, LanguageData>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$dumpData$$inlined$deepCopyConcurrentMap$5
        }.getType();
        Intrinsics.checkNotNull(type7);
        this.u = (ConcurrentHashMap) C0LWQ.LIZ(concurrentHashMap5, type7);
        ConcurrentHashMap<C1374010lka, SubmitAudioBody> concurrentHashMap6 = this.h;
        Type type8 = new TypeToken<ConcurrentHashMap<C1374010lka, SubmitAudioBody>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$dumpData$$inlined$deepCopyConcurrentMap$6
        }.getType();
        Intrinsics.checkNotNull(type8);
        this.v = (ConcurrentHashMap) C0LWQ.LIZ(concurrentHashMap6, type8);
        ConcurrentHashMap<C1374010lka, ArrayList<UtteranceWithWords>> concurrentHashMap7 = this.i;
        Type type9 = new TypeToken<ConcurrentHashMap<C1374010lka, ArrayList<UtteranceWithWords>>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$dumpData$$inlined$deepCopyConcurrentMap$7
        }.getType();
        Intrinsics.checkNotNull(type9);
        this.w = (ConcurrentHashMap) C0LWQ.LIZ(concurrentHashMap7, type9);
        HighlightResponse highlightResponse2 = this.j;
        Type type10 = new TypeToken<HighlightResponse>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$dumpData$$inlined$deepCopy$3
        }.getType();
        Intrinsics.checkNotNull(type10);
        this.x = (HighlightResponse) C0LWQ.LIZ(highlightResponse2, type10);
        ArrayList<FrameFaceResult> arrayList2 = this.k;
        Type type11 = new TypeToken<ArrayList<FrameFaceResult>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$dumpData$$inlined$deepCopy$4
        }.getType();
        Intrinsics.checkNotNull(type11);
        this.y = (ArrayList) C0LWQ.LIZ(arrayList2, type11);
        ConcurrentHashMap<String, MiniDraftModel> concurrentHashMap8 = this.l;
        Type type12 = new TypeToken<ConcurrentHashMap<String, MiniDraftModel>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$dumpData$$inlined$deepCopyConcurrentMap$8
        }.getType();
        Intrinsics.checkNotNull(type12);
        this.z = (ConcurrentHashMap) C0LWQ.LIZ(concurrentHashMap8, type12);
    }

    @Override // X.InterfaceC1371980lhJ
    public final Flow<AbstractC1371870lh8<SubmitAudioBody>> Va0(SlotsType recognizeType, boolean z) {
        Intrinsics.checkNotNullParameter(recognizeType, "recognizeType");
        SubtitleMobExtKt.LIZ = System.currentTimeMillis();
        return FlowKt.flow(new SubtitleRecognitionComponent$recognize$1(this, recognizeType, z, null));
    }

    public static Object t0(Task task, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        task.continueWith(new AContinuationS677S0100000_29(cancellableContinuationImpl, 6));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public SubtitleRecognitionComponent(ObjectContainer diContainer, C694510R5y receiveUndoRedoEvent) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(receiveUndoRedoEvent, "receiveUndoRedoEvent");
        this.a = diContainer;
        this.b = receiveUndoRedoEvent;
        this.c = this;
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        SlotsType slotsType = SlotsType.ORIGINAL;
        this.f = slotsType;
        this.g = new ConcurrentHashMap<>();
        this.h = new ConcurrentHashMap<>();
        this.i = new ConcurrentHashMap<>();
        this.l = new ConcurrentHashMap<>();
        this.f13521m = slotsType;
        this.n = new ConcurrentHashMap<>();
        this.o = new ConcurrentHashMap<>();
        this.p = new ConcurrentHashMap<>();
        this.s = new ConcurrentHashMap<>();
        this.f13522t = slotsType;
        this.u = new ConcurrentHashMap<>();
        this.v = new ConcurrentHashMap<>();
        this.w = new ConcurrentHashMap<>();
        this.z = new ConcurrentHashMap<>();
        this.A = new CompositeDisposable();
        this.B = "";
        this.F = ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
        this.G = "chenwei.hander";
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        r10 = (r8.getStartTime() + r8.getEndTime()) / 2;
        r7 = r15.size() - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
    
        if (r9 >= r7) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0077, code lost:
    
        r6 = (r9 + r7) / 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0087, code lost:
    
        if (((com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult) r15.get(r6)).getTimeStamp() >= r10) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0089, code lost:
    
        r9 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008c, code lost:
    
        r7 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0090, code lost:
    
        if (r9 <= 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        if (r9 >= r15.size()) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ba, code lost:
    
        if (java.lang.Math.abs(((com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult) r15.get(r9 - 1)).getTimeStamp() - r10) >= java.lang.Math.abs(((com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult) r15.get(r9)).getTimeStamp() - r10)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bc, code lost:
    
        r9 = r15.get(r9 - 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, "get(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c7, code lost:
    
        r9 = (com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult) r9;
        r5.add(r9.copy(r10, r9.frameWidth, r9.frameHeight, r9.faces));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d6, code lost:
    
        r9 = r15.get(r9);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, "get(...)");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String B0(java.util.ArrayList r14, java.util.ArrayList r15) {
        /*
            boolean r0 = r15.isEmpty()
            java.lang.String r4 = "toJson(...)"
            if (r0 != 0) goto Lec
            int r1 = r14.size()
            int r0 = r15.size()
            if (r1 == r0) goto Lec
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r3 = r14.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        L20:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Le0
            java.lang.Object r8 = r3.next()
            java.lang.String r0 = "next(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords r8 = (com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords) r8
            java.util.Iterator r12 = r15.iterator()
        L35:
            boolean r0 = r12.hasNext()
            r9 = 0
            if (r0 == 0) goto L63
            java.lang.Object r10 = r12.next()
            r11 = r10
            com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult r11 = (com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult) r11
            long r6 = r11.getTimeStamp()
            int r0 = r8.getStartTime()
            long r0 = (long) r0
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r2 < 0) goto L35
            long r6 = r11.getTimeStamp()
            int r0 = r8.getEndTime()
            long r0 = (long) r0
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r2 > 0) goto L35
            if (r10 == 0) goto L63
            r5.add(r10)
            goto L20
        L63:
            int r1 = r8.getStartTime()
            int r0 = r8.getEndTime()
            int r1 = r1 + r0
            int r0 = r1 / 2
            long r10 = (long) r0
            int r0 = r15.size()
            int r7 = r0 + (-1)
        L75:
            if (r9 >= r7) goto L8e
            int r0 = r9 + r7
            int r6 = r0 / 2
            java.lang.Object r0 = r15.get(r6)
            com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult r0 = (com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult) r0
            long r1 = r0.getTimeStamp()
            int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r0 >= 0) goto L8c
            int r9 = r6 + 1
            goto L75
        L8c:
            r7 = r6
            goto L75
        L8e:
            java.lang.String r6 = "get(...)"
            if (r9 <= 0) goto Ld6
            int r0 = r15.size()
            if (r9 >= r0) goto Lbc
            int r0 = r9 + (-1)
            java.lang.Object r0 = r15.get(r0)
            com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult r0 = (com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult) r0
            long r0 = r0.getTimeStamp()
            long r0 = r0 - r10
            long r7 = java.lang.Math.abs(r0)
            java.lang.Object r0 = r15.get(r9)
            com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult r0 = (com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult) r0
            long r0 = r0.getTimeStamp()
            long r0 = r0 - r10
            long r1 = java.lang.Math.abs(r0)
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 >= 0) goto Ld6
        Lbc:
            int r0 = r9 + (-1)
            java.lang.Object r9 = r15.get(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r6)
            com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult r9 = (com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult) r9
        Lc7:
            float r12 = r9.frameWidth
            float r13 = r9.frameHeight
            java.util.List<com.ss.android.ugc.aweme.xray.frame.face_detect.FaceDetection> r14 = r9.faces
            com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult r0 = r9.copy(r10, r12, r13, r14)
            r5.add(r0)
            goto L20
        Ld6:
            java.lang.Object r9 = r15.get(r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r6)
            com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult r9 = (com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult) r9
            goto Lc7
        Le0:
            com.google.gson.Gson r0 = com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory.LIZLLL()
            java.lang.String r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            return r0
        Lec:
            com.google.gson.Gson r0 = com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory.LIZLLL()
            java.lang.String r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r15)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent.B0(java.util.ArrayList, java.util.ArrayList):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object N0(java.lang.String r11, kotlin.coroutines.Continuation<? super X.AbstractC1371870lh8<java.lang.String>> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$uploadAudio$1
            if (r0 == 0) goto L9d
            r6 = r12
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$uploadAudio$1 r6 = (com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$uploadAudio$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9d
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r9 = 2
            r4 = 0
            r8 = 1
            if (r0 == 0) goto L34
            if (r0 == r8) goto Lad
            if (r0 != r9) goto La5
            java.lang.Object r7 = r6.L$0
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            T r0 = r7.element
            if (r0 != 0) goto La4
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            return r4
        L34:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = com.ss.android.ugc.aweme.tools.infini.subtitle.SelectAudioTrackSubtitles.LIZIZ()
            if (r0 == 0) goto L6d
            java.util.concurrent.CountDownLatch r7 = new java.util.concurrent.CountDownLatch
            r7.<init>(r8)
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            com.ss.android.ugc.aweme.upload.UploadScene r3 = com.ss.android.ugc.aweme.upload.UploadScene.Subtitle
            X.0lkY r2 = new X.0lkY
            r2.<init>()
            r1 = 888(0x378, float:1.244E-42)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r1 = kotlin.jvm.internal.AFLambdaS365S0000000_12.get$arr$(r1)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r1 = (kotlin.jvm.internal.AFLambdaS365S0000000_12) r1
            X.C1374160lkp.LIZ(r2, r3, r11, r1)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$uploadAudio$4 r1 = new com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$uploadAudio$4
            r1.<init>(r7, r4)
            r6.L$0 = r0
            r6.label = r8
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r1 != r5) goto Lb4
            return r5
        L6d:
            java.util.concurrent.CountDownLatch r3 = new java.util.concurrent.CountDownLatch
            r3.<init>(r8)
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            com.ss.android.ugc.aweme.upload.UploadScene r2 = com.ss.android.ugc.aweme.upload.UploadScene.Subtitle
            X.0lkZ r1 = new X.0lkZ
            r1.<init>()
            r0 = 889(0x379, float:1.246E-42)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r0 = kotlin.jvm.internal.AFLambdaS365S0000000_12.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r0 = (kotlin.jvm.internal.AFLambdaS365S0000000_12) r0
            X.C1374160lkp.LIZ(r1, r2, r11, r0)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$uploadAudio$7 r0 = new com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$uploadAudio$7
            r0.<init>(r3, r4)
            r6.L$0 = r7
            r6.label = r9
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)
            if (r0 != r5) goto L2a
            return r5
        L9d:
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$uploadAudio$1 r6 = new com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$uploadAudio$1
            r6.<init>(r10, r12)
            goto L12
        La4:
            return r0
        La5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lad:
            java.lang.Object r0 = r6.L$0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            kotlin.ResultKt.throwOnFailure(r1)
        Lb4:
            T r2 = r0.element
            if (r2 != 0) goto Lc6
            X.0lh9 r2 = new X.0lh9
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Upload failed"
            r1.<init>(r0)
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.RecognitionStage r0 = com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.RecognitionStage.AUDIO_UPLOAD
            r2.<init>(r0, r1)
        Lc6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent.N0(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC1371980lhJ
    public final void qN(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                return;
            }
            this.f = this.f13521m;
            this.g = this.n;
            this.h = this.o;
            this.i = this.p;
            this.j = this.q;
            this.k = this.r;
            this.l = this.s;
        }
        if (z2) {
            this.f = this.f13522t;
            ConcurrentHashMap<SlotsType, LanguageData> concurrentHashMap = this.u;
            Type type = new TypeToken<ConcurrentHashMap<SlotsType, LanguageData>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$restoreData$$inlined$deepCopyConcurrentMap$1
            }.getType();
            Intrinsics.checkNotNull(type);
            this.g = (ConcurrentHashMap) C0LWQ.LIZ(concurrentHashMap, type);
            ConcurrentHashMap<C1374010lka, SubmitAudioBody> concurrentHashMap2 = this.v;
            Type type2 = new TypeToken<ConcurrentHashMap<C1374010lka, SubmitAudioBody>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$restoreData$$inlined$deepCopyConcurrentMap$2
            }.getType();
            Intrinsics.checkNotNull(type2);
            this.h = (ConcurrentHashMap) C0LWQ.LIZ(concurrentHashMap2, type2);
            ConcurrentHashMap<C1374010lka, ArrayList<UtteranceWithWords>> concurrentHashMap3 = this.w;
            Type type3 = new TypeToken<ConcurrentHashMap<C1374010lka, ArrayList<UtteranceWithWords>>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$restoreData$$inlined$deepCopyConcurrentMap$3
            }.getType();
            Intrinsics.checkNotNull(type3);
            this.i = (ConcurrentHashMap) C0LWQ.LIZ(concurrentHashMap3, type3);
            HighlightResponse highlightResponse = this.x;
            Type type4 = new TypeToken<HighlightResponse>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$restoreData$$inlined$deepCopy$1
            }.getType();
            Intrinsics.checkNotNull(type4);
            this.j = (HighlightResponse) C0LWQ.LIZ(highlightResponse, type4);
            ArrayList<FrameFaceResult> arrayList = this.y;
            Type type5 = new TypeToken<ArrayList<FrameFaceResult>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$restoreData$$inlined$deepCopy$2
            }.getType();
            Intrinsics.checkNotNull(type5);
            this.k = (ArrayList) C0LWQ.LIZ(arrayList, type5);
            ConcurrentHashMap<String, MiniDraftModel> concurrentHashMap4 = this.z;
            Type type6 = new TypeToken<ConcurrentHashMap<String, MiniDraftModel>>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$restoreData$$inlined$deepCopyConcurrentMap$4
            }.getType();
            Intrinsics.checkNotNull(type6);
            this.l = (ConcurrentHashMap) C0LWQ.LIZ(concurrentHashMap4, type6);
        }
    }

    @Override // X.InterfaceC1371980lhJ
    public final void yj0(UtteranceWithWords preItem, UtteranceWithWords currentItem) {
        Object next;
        Intrinsics.checkNotNullParameter(preItem, "preItem");
        Intrinsics.checkNotNullParameter(currentItem, "currentItem");
        Iterator it = CollectionsKt___CollectionsKt.withIndex(np()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                UtteranceWithWords utteranceWithWords = (UtteranceWithWords) ((IndexedValue) next).getValue();
                if (utteranceWithWords.getStartTime() == preItem.getStartTime() && utteranceWithWords.getEndTime() == preItem.getEndTime()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IndexedValue indexedValue = (IndexedValue) next;
        if (indexedValue != null) {
            int index = indexedValue.getIndex();
            ArrayList<UtteranceWithWords> arrayList = this.i.get(u0());
            if (arrayList != null) {
                arrayList.add(index + 1, currentItem);
            }
            ArrayList<UtteranceWithWords> arrayList2 = this.i.get(u0());
            if (arrayList2 != null) {
                arrayList2.add(index + 1, new UtteranceWithWords(currentItem.getEndTime(), currentItem.getEndTime(), "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F0(java.lang.String r24, kotlin.coroutines.Continuation<? super X.AbstractC1371870lh8<com.ss.android.ugc.aweme.shortvideo.subtitle.IntelligentPackResult>> r25) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent.F0(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0183  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x0(com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SlotsType r9, kotlin.coroutines.Continuation<? super X.AbstractC1371870lh8<java.lang.String>> r10) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent.x0(com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SlotsType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0197 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0225 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0265  */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.util.ArrayList] */
    @Override // X.InterfaceC1371980lhJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mv(java.lang.String r22, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.subtitle.MiniDraftModel> r23) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent.mv(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC1371980lhJ
    public final void cs(final SlotsType recognizeType, final String language, final InterfaceC1374030lkc listener) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(recognizeType, "recognizeType");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (recognizeType != this.f) {
            this.C = true;
        }
        ArrayList<UtteranceWithWords> arrayList = this.i.get(new C1374010lka(recognizeType, language));
        if (arrayList != null) {
            this.f = recognizeType;
            LanguageData languageData = this.g.get(recognizeType);
            if (languageData != null) {
                languageData.setCurrentLanguage(language);
            }
            listener.LIZ(arrayList);
            return;
        }
        listener.LIZIZ();
        if (!TextUtils.isEmpty(this.B) && !this.C) {
            if (!ABManager.getInstance().getBooleanValue(true, "anr_fix_block_on_main_thread", 31744, true)) {
                SubtitleApi.LIZ.getClass();
                Intrinsics.checkNotNullExpressionValue(SubtitleApi.Companion.LIZ().query(this.B, Boolean.valueOf(Intrinsics.areEqual(language, "mandarin"))).continueWith(new bolts.Continuation() { // from class: X.0lkX
                    @Override // bolts.Continuation
                    public final TContinuationResult then(Task<SubmitAudioBody> task) {
                        Intrinsics.checkNotNull(task);
                        if (task.isCancelled()) {
                            listener.onError("task.isCancelled");
                        } else if (task.isFaulted()) {
                            listener.onError("task.isFaulted");
                        } else {
                            SubtitleRecognitionComponent subtitleRecognitionComponent = this;
                            SlotsType slotsType = recognizeType;
                            subtitleRecognitionComponent.f = slotsType;
                            LanguageData languageData2 = subtitleRecognitionComponent.g.get(slotsType);
                            if (languageData2 != null) {
                                languageData2.setCurrentLanguage(language);
                            }
                            SubtitleRecognitionComponent subtitleRecognitionComponent2 = this;
                            subtitleRecognitionComponent2.h.put(subtitleRecognitionComponent2.u0(), task.getResult());
                            ArrayList<UtteranceWithWords> arrayListS0 = this.s0(new ArrayList<>(task.getResult().getVideoCaption().getUtterances()));
                            BuildersKt__BuildersKt.runBlocking$default(null, new SubtitleRecognitionComponent$requestAnotherSubtitle$4$1(listener, this, null), 1, null);
                            listener.LIZ(arrayListS0);
                        }
                        return (TContinuationResult) Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR), "continueWith(...)");
                return;
            } else {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new SubtitleRecognitionComponent$requestAnotherSubtitle$3(this, language, listener, recognizeType, null), 3, null);
                return;
            }
        }
        if (this.g.get(recognizeType) == null) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(language, "mandarin") && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.E = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new SubtitleRecognitionComponent$requestAnotherSubtitle$2(this, recognizeType, z2, language, listener, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074 A[Catch: Exception -> 0x01a2, TryCatch #2 {Exception -> 0x01a2, blocks: (B:30:0x00b6, B:31:0x00b9, B:33:0x00bf, B:35:0x00d4, B:38:0x00de, B:41:0x00e5, B:46:0x00f5, B:44:0x00ed, B:45:0x00f4, B:47:0x015e, B:22:0x006e, B:24:0x0074, B:27:0x009f, B:49:0x0176), top: B:62:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0176 A[Catch: Exception -> 0x01a2, TryCatch #2 {Exception -> 0x01a2, blocks: (B:30:0x00b6, B:31:0x00b9, B:33:0x00bf, B:35:0x00d4, B:38:0x00de, B:41:0x00e5, B:46:0x00f5, B:44:0x00ed, B:45:0x00f4, B:47:0x015e, B:22:0x006e, B:24:0x0074, B:27:0x009f, B:49:0x0176), top: B:62:0x001e }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object I0(java.lang.String r13, com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SlotsType r14, boolean r15, kotlin.coroutines.Continuation<? super X.AbstractC1371870lh8<com.ss.android.ugc.aweme.shortvideo.subtitle.SubmitAudioBody>> r16) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent.I0(java.lang.String, com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SlotsType, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
