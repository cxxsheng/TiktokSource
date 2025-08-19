package com.ss.android.ugc.aweme.servicimpl.common;

import X.C1102910ehK;
import X.C1121880fBv;
import X.C1121890fBw;
import X.C446060HUj;
import X.C756600TfL;
import X.C974190bLi;
import X.InterfaceC698680RLz;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.port.in.common.VqScoreFrom;
import com.ss.android.ugc.aweme.property.VideoQualityScoreEnable;
import com.ss.android.ugc.aweme.property.VideoQualityScoreImageEnable;
import com.ss.android.ugc.aweme.property.VideoQualityScoreModelName;
import com.ss.android.ugc.aweme.property.VideoQualityScoreSampleRate;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import com.ss.android.vesdk.VEBMFAlgoProcessor;
import com.ss.ugc.effectplatform.algorithm.AlgorithmModelResourceFinder;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import java.net.URI;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes19.dex */
public final class CreativeVideoQualityServiceImpl implements InterfaceC698680RLz {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(445));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(256));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 312));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(827));

    public final C446060HUj LJIIJ() {
        return (C446060HUj) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC698680RLz
    public final void LJFF() {
        if (!VideoQualityScoreImageEnable.LIZ()) {
            return;
        }
        C1102910ehK c1102910ehK = (C1102910ehK) this.LIZJ.getValue();
        VEBMFAlgoProcessor vEBMFAlgoProcessor = c1102910ehK.LJ;
        if (vEBMFAlgoProcessor != null) {
            vEBMFAlgoProcessor.destroy();
        }
        c1102910ehK.LJ = null;
    }

    @Override // X.InterfaceC698680RLz
    public final String LJIIIZ() {
        if (!VideoQualityScoreEnable.LIZ()) {
            return null;
        }
        return ((C1121890fBw) this.LIZ.getValue()).LIZ();
    }

    @Override // X.InterfaceC698680RLz
    public final Float LJI(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!VideoQualityScoreImageEnable.LIZ()) {
            return null;
        }
        Float fLIZIZ = LJIIJ().LIZIZ(filePath);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVqScore score: ");
        sb.append(fLIZIZ);
        sb.append(", filePath: ");
        sb.append(filePath);
        C756600TfL.LIZLLL(StringBuilderCache.release(sb));
        return fLIZIZ;
    }

    @Override // X.InterfaceC698680RLz
    public final void LJII(final Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final C1121890fBw c1121890fBw = (C1121890fBw) this.LIZ.getValue();
        c1121890fBw.getClass();
        final String str = (String) VideoQualityScoreModelName.LIZ.getValue();
        DownloadableModelSupport.getInstance().fetchResourcesWithModelNames(0, new String[]{str}, new FetchResourcesListener() { // from class: X.0fBy
            @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
            public final void onSuccess() {
                AlgorithmModelResourceFinder resourceFinder = AlgorithmResourceManager.Companion.getInstance().getResourceFinder();
                String str2 = str;
                Intrinsics.checkNotNull(str2);
                String strRealFindResourceUri = resourceFinder.realFindResourceUri(0, null, str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadVqScoreModel onSuccess, modelPath=");
                sb.append(strRealFindResourceUri);
                C756600TfL.LIZ(StringBuilderCache.release(sb));
                if (TextUtils.isEmpty(strRealFindResourceUri)) {
                    callback.invoke("");
                    return;
                }
                String path = URI.create(strRealFindResourceUri).getPath();
                C1121890fBw c1121890fBw2 = c1121890fBw;
                Intrinsics.checkNotNull(path);
                c1121890fBw2.LIZIZ = path;
                callback.invoke(path);
                c1121890fBw.LIZ.storeString("vq_score_model_path", path);
            }

            @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
            public final void onFailed(Exception exc) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadVqScoreModel onFailed, e=");
                sb.append(exc);
                C756600TfL.LIZJ(StringBuilderCache.release(sb));
            }
        });
    }

    @Override // X.InterfaceC698680RLz
    public final Float LIZIZ(String filePath, boolean z) {
        Intrinsics.checkNotNullParameter(filePath, "compileFilePath");
        C974190bLi c974190bLi = (C974190bLi) this.LIZLLL.getValue();
        if (z) {
            filePath = C1121880fBv.LIZ(filePath);
        }
        c974190bLi.getClass();
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        ArrayList<Float> arrayList = c974190bLi.LIZ.get(C974190bLi.LIZ(filePath));
        if (arrayList != null) {
            return Float.valueOf((float) CollectionsKt___CollectionsKt.averageOfFloat(arrayList));
        }
        return null;
    }

    public final void LJIIJJI(Float f, String filePath) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeVqScore vqScore: ");
        sb.append(f);
        sb.append(", filePath: ");
        sb.append(filePath);
        C756600TfL.LIZLLL(StringBuilderCache.release(sb));
        if (f != null) {
            float fFloatValue = f.floatValue();
            C446060HUj c446060HUjLJIIJ = LJIIJ();
            c446060HUjLJIIJ.getClass();
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            c446060HUjLJIIJ.LIZ.put(C446060HUj.LIZ(filePath), Float.valueOf(fFloatValue));
        }
    }

    @Override // X.InterfaceC698680RLz
    public final void LIZJ(String filePath, VqScoreFrom from) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(from, "from");
        if (!VideoQualityScoreImageEnable.LIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runVqScore from: ");
        sb.append(from);
        sb.append(", filePath: ");
        sb.append(filePath);
        C756600TfL.LIZLLL(StringBuilderCache.release(sb));
        if (LJIIJ().LIZIZ(filePath) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("runVqScore hitCache score:");
            sb2.append(LJIIJ().LIZIZ(filePath));
            sb2.append(", from: ");
            sb2.append(from);
            sb2.append(", filePath: ");
            sb2.append(filePath);
            C756600TfL.LIZLLL(StringBuilderCache.release(sb2));
            return;
        }
        C1102910ehK c1102910ehK = (C1102910ehK) this.LIZJ.getValue();
        c1102910ehK.getClass();
        int i = c1102910ehK.LJFF + 1;
        c1102910ehK.LJFF = i;
        int iIntValue = ((Number) VideoQualityScoreSampleRate.LIZ.getValue()).intValue();
        int i2 = i % iIntValue;
        if (i2 + (iIntValue & (((i2 ^ iIntValue) & ((-i2) | i2)) >> 31)) != 0) {
            C756600TfL.LIZLLL("VqScoreExecutor addTask hit sample");
            return;
        }
        c1102910ehK.LJFF = 0;
        if (!CoroutineScopeKt.isActive(c1102910ehK.LIZLLL)) {
            C756600TfL.LIZLLL("VqScoreExecutor addTask scope canceled");
        } else {
            BuildersKt__Builders_commonKt.launch$default(c1102910ehK.LIZLLL, null, null, new VqScoreExecutor$addTask$1(c1102910ehK, filePath, null), 3, null);
        }
    }

    @Override // X.InterfaceC698680RLz
    public final Float LJ(String filePath, VqScoreFrom from) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(from, "from");
        if (!VideoQualityScoreImageEnable.LIZ()) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runVqScoreSync from: ");
        sb.append(from);
        sb.append(", filePath: ");
        sb.append(filePath);
        C756600TfL.LIZLLL(StringBuilderCache.release(sb));
        if (LJIIJ().LIZIZ(filePath) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("runVqScoreSync hitCache score:");
            sb2.append(LJIIJ().LIZIZ(filePath));
            sb2.append(", from: ");
            sb2.append(from);
            sb2.append(", filePath: ");
            sb2.append(filePath);
            C756600TfL.LIZLLL(StringBuilderCache.release(sb2));
            return LJIIJ().LIZIZ(filePath);
        }
        C1102910ehK c1102910ehK = (C1102910ehK) this.LIZJ.getValue();
        c1102910ehK.getClass();
        try {
            return (Float) BuildersKt__BuildersKt.runBlocking$default(null, new VqScoreExecutor$addTaskSync$1(c1102910ehK, filePath, null), 1, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.com.VqScoreExecutor", "addTaskSync", "java/lang/Exception", ProfileManager.VERSION);
            C1102910ehK.LIZ(e);
            return null;
        }
    }

    @Override // X.InterfaceC698680RLz
    public final void LIZ(Context context, String title, String message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.InterfaceC698680RLz
    public final void LIZLLL(String filePath, Float f, VqScoreFrom from) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeVqScore from: ");
        sb.append(from);
        sb.append(", vqScore: ");
        sb.append(f);
        sb.append(", filePath: ");
        sb.append(filePath);
        C756600TfL.LIZLLL(StringBuilderCache.release(sb));
        LJIIJJI(f, filePath);
    }

    @Override // X.InterfaceC698680RLz
    public final void LJIIIIZZ(String filePath, Float f, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(filePath, "compileFilePath");
        if (f != null) {
            f.floatValue();
            if (z) {
                C974190bLi c974190bLi = (C974190bLi) this.LIZLLL.getValue();
                if (z2) {
                    filePath = C1121880fBv.LIZ(filePath);
                }
                float fFloatValue = f.floatValue();
                c974190bLi.getClass();
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                String strLIZ = C974190bLi.LIZ(filePath);
                c974190bLi.LIZ.remove(strLIZ);
                c974190bLi.LIZ.put(strLIZ, CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(fFloatValue)));
                return;
            }
            C974190bLi c974190bLi2 = (C974190bLi) this.LIZLLL.getValue();
            if (z2) {
                filePath = C1121880fBv.LIZ(filePath);
            }
            float fFloatValue2 = f.floatValue();
            c974190bLi2.getClass();
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            String strLIZ2 = C974190bLi.LIZ(filePath);
            ArrayList<Float> arrayList = c974190bLi2.LIZ.get(strLIZ2);
            if (arrayList != null) {
                arrayList.add(Float.valueOf(fFloatValue2));
            } else {
                c974190bLi2.LIZ.put(strLIZ2, CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(fFloatValue2)));
            }
        }
    }
}
