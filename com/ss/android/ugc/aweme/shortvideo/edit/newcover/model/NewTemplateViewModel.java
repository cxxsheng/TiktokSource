package com.ss.android.ugc.aweme.shortvideo.edit.newcover.model;

import X.C098S;
import X.C0U34;
import X.C0U52;
import X.C0U58;
import X.C0U5C;
import X.C0U5E;
import X.C0U5G;
import X.C770610U4q;
import X.C770790U5i;
import X.C770840U5n;
import Y.AConsumerS105S0100000_18;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.imagetemplate.api.TemplatePanelApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS17S1100100_18;
import kotlin.jvm.internal.ALambdaS46S0100100_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class NewTemplateViewModel extends ViewModel {
    public static final /* synthetic */ int j = 0;
    public RecentUseViewModel a;
    public TemplateScene b;
    public NleCoverEditDraftModel c;
    public Disposable d;
    public Disposable e;
    public Disposable f;
    public C0U58 h;
    public final NextLiveData<Unit> g = new NextLiveData<>();
    public final C770610U4q i = new C770610U4q();

    public final Pair<Integer, Integer> al1() {
        Pair<Integer, Integer> value = this.i.LJ.getValue();
        if (value == null) {
            return new Pair<>(-1, -1);
        }
        return value;
    }

    public final boolean el1() {
        Pair<Integer, Integer> value = this.i.LJ.getValue();
        if (value != null && value.getFirst().intValue() == -1) {
            return false;
        }
        Pair<Integer, Integer> value2 = this.i.LJ.getValue();
        if ((value2 == null || value2.getSecond().intValue() != -1) && this.i.LIZLLL != null) {
            return true;
        }
        return false;
    }

    public final void Zk1(boolean z) {
        try {
            C0U58 c0u58 = this.h;
            if (c0u58 != null && z) {
                NewCoverMob.Companion.LJ(System.currentTimeMillis() - c0u58.LIZ, ImageTemplateScene.NEW_COVER);
            }
            this.h = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.new4.mo.new94", "endlo", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void bl1(String categoryIds) {
        String draftCoverTemplateId;
        Intrinsics.checkNotNullParameter(categoryIds, "categoryIds");
        NleCoverEditDraftModel nleCoverEditDraftModel = this.c;
        if (nleCoverEditDraftModel == null || (draftCoverTemplateId = nleCoverEditDraftModel.getDraftCoverTemplateId()) == null) {
            draftCoverTemplateId = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = TemplatePanelApi.LIZ;
        ImageTemplateScene imageTemplateScene = ImageTemplateScene.NEW_COVER;
        String strNLEImage_getMaxVersion = NLEImageSwigJNI.NLEImage_getMaxVersion();
        Intrinsics.checkNotNullExpressionValue(strNLEImage_getMaxVersion, "getMaxVersion(...)");
        this.e = TemplatePanelApi.LJI(imageTemplateScene, strNLEImage_getMaxVersion, categoryIds).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS17S1100100_18(this, jCurrentTimeMillis, draftCoverTemplateId, 0), 16), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 114), 16));
    }

    public final void cl1(String templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Lazy lazy = TemplatePanelApi.LIZ;
        this.f = TemplatePanelApi.LIZJ(templateId).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 118), 16), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 119), 16));
    }

    public final C0U52 Yk1(C0U5G t1) {
        int iIntValue;
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Long lLJFF = t1.LJFF();
        Integer numLIZ = t1.LIZ();
        String strLJIIJ = t1.LJIIJ();
        Long lLJIIIIZZ = t1.LJIIIIZZ();
        String strLJIIL = t1.LJIIL();
        String str = "";
        if (strLJIIL == null) {
            strLJIIL = "";
        }
        String strLIZJ = t1.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        Integer numLJIILIIL = t1.LJIILIIL();
        Integer numLJ = t1.LJ();
        String strLJII = t1.LJII();
        if (strLJII == null) {
            strLJII = "";
        }
        String strLJIIJJI = t1.LJIIJJI();
        if (strLJIIJJI == null) {
            strLJIIJJI = "";
        }
        C770790U5i c770790U5iLIZIZ = t1.LIZIZ();
        if (c770790U5iLIZIZ == null) {
            c770790U5iLIZIZ = null;
        }
        String strLIZLLL = t1.LIZLLL();
        if (strLIZLLL != null) {
            str = strLIZLLL;
        }
        C770840U5n c770840U5nLJI = t1.LJI();
        Integer numLJIIIZ = t1.LJIIIZ();
        if (numLJIIIZ != null) {
            iIntValue = numLJIIIZ.intValue();
        } else {
            iIntValue = -1;
        }
        C0U52 c0u52 = new C0U52(lLJFF, numLIZ, strLJIIJ, 1, lLJIIIIZZ, strLJIIL, strLIZJ, numLJIILIIL, numLJ, strLJII, strLJIIJJI, c770790U5iLIZIZ, null, str, c770840U5nLJI, null, Integer.valueOf(iIntValue));
        String strLIZIZ = c0u52.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() > 0) {
            if (StringsKt__StringsKt.startsWith$default((CharSequence) strLIZIZ, '\"', false, 2, (Object) null)) {
                String strSubstring = strLIZIZ.substring(1, strLIZIZ.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                jsonObject = (JsonObject) GsonUtil.fromJson(StringsKt__StringsJVMKt.replace$default(strSubstring, "\\", "", false, 4, (Object) null), JsonObject.class);
            } else {
                jsonObject = (JsonObject) GsonUtil.fromJson(strLIZIZ, JsonObject.class);
            }
            JsonElement jsonElement = jsonObject.get("is_horizontal");
            if (jsonElement != null) {
                jsonElement.getAsInt();
            }
        }
        return c0u52;
    }

    public final List<C0U52> dl1(boolean z, C0U5C categoryItem) {
        NextLiveData<Pair<Boolean, List<C0U52>>> nextLiveData;
        Pair<Boolean, List<C0U52>> value;
        List<C0U52> second;
        Intrinsics.checkNotNullParameter(categoryItem, "categoryItem");
        if (Intrinsics.areEqual(categoryItem.LIZ(), "__local__use_recent")) {
            RecentUseViewModel recentUseViewModel = this.a;
            if (recentUseViewModel == null || (nextLiveData = recentUseViewModel.e) == null || (value = nextLiveData.getValue()) == null || (second = value.getSecond()) == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return second;
        }
        if (z) {
            return this.i.LIZIZ.get(categoryItem);
        }
        return this.i.LIZJ.get(categoryItem);
    }

    public final void fl1(NleCoverEditDraftModel nleCoverEditDraftModel, Boolean bool) {
        String draftCoverTemplateId;
        int previewAspectRatio;
        boolean z;
        boolean z2;
        LinkedHashMap<C0U5C, List<C0U52>> linkedHashMap;
        CoverClipParams coverClipParams;
        this.c = nleCoverEditDraftModel;
        this.h = new C0U58();
        NleCoverEditDraftModel nleCoverEditDraftModel2 = this.c;
        if (nleCoverEditDraftModel2 == null || (draftCoverTemplateId = nleCoverEditDraftModel2.getDraftCoverTemplateId()) == null) {
            draftCoverTemplateId = "";
        }
        NleCoverEditDraftModel nleCoverEditDraftModel3 = this.c;
        if (nleCoverEditDraftModel3 != null && (coverClipParams = nleCoverEditDraftModel3.getCoverClipParams()) != null) {
            previewAspectRatio = coverClipParams.getPreviewAspectRatio();
        } else {
            previewAspectRatio = 0;
        }
        if (previewAspectRatio != 1) {
            z = true;
        } else {
            z = false;
        }
        C770610U4q c770610U4q = this.i;
        if (c770610U4q.LIZ.isEmpty() || (c770610U4q.LIZIZ.isEmpty() && c770610U4q.LIZJ.isEmpty())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && C098S.LIZ(bool)) {
            if (draftCoverTemplateId.length() > 0) {
                C770610U4q c770610U4q2 = this.i;
                if (z) {
                    linkedHashMap = c770610U4q2.LIZIZ;
                } else {
                    linkedHashMap = c770610U4q2.LIZJ;
                }
                Set<C0U5C> setKeySet = linkedHashMap.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                Iterator<T> it = setKeySet.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    List<C0U52> list = linkedHashMap.get(next);
                    if (list != null) {
                        int i = 0;
                        for (Object obj : list) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C0U52 c0u52 = (C0U52) obj;
                            Long lLJFF = c0u52.LJFF();
                            long j2 = Long.parseLong(draftCoverTemplateId);
                            if (lLJFF != null && lLJFF.longValue() == j2) {
                                C770610U4q c770610U4q3 = this.i;
                                c770610U4q3.LJ.setValue(new Pair<>(Integer.valueOf(c770610U4q3.LIZ.indexOf(next)), Integer.valueOf(i)));
                                this.i.LIZLLL = c0u52;
                                break loop0;
                            }
                            i = i2;
                        }
                    }
                }
            } else {
                C770610U4q c770610U4q4 = this.i;
                c770610U4q4.LIZLLL = null;
                c770610U4q4.LJ.postValue(new Pair<>(-1, -1));
            }
            TemplateScene templateScene = this.b;
            if (templateScene != null) {
                templateScene.F21();
            }
            Zk1(true);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(draftCoverTemplateId)) {
            Lazy lazy = TemplatePanelApi.LIZ;
            ImageTemplateScene imageTemplateScene = ImageTemplateScene.NEW_COVER;
            String strNLEImage_getMaxVersion = NLEImageSwigJNI.NLEImage_getMaxVersion();
            Intrinsics.checkNotNullExpressionValue(strNLEImage_getMaxVersion, "getMaxVersion(...)");
            this.d = TemplatePanelApi.LJII(imageTemplateScene, strNLEImage_getMaxVersion, null).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS46S0100100_18(jCurrentTimeMillis, this, 2), 16), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 115), 16));
            return;
        }
        Lazy lazy2 = TemplatePanelApi.LIZ;
        ImageTemplateScene imageTemplateScene2 = ImageTemplateScene.NEW_COVER;
        String strNLEImage_getMaxVersion2 = NLEImageSwigJNI.NLEImage_getMaxVersion();
        Intrinsics.checkNotNullExpressionValue(strNLEImage_getMaxVersion2, "getMaxVersion(...)");
        this.d = Observable.zip(TemplatePanelApi.LIZJ(draftCoverTemplateId).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())), TemplatePanelApi.LJII(imageTemplateScene2, strNLEImage_getMaxVersion2, null).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())), new BiFunction<C0U34, C0U5E, String>() { // from class: X.0U59
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0175  */
            @Override // io.reactivex.functions.BiFunction
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String apply(X.C0U34 r22, X.C0U5E r23) {
                /*
                    Method dump skipped, instructions count: 730
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0U59.apply(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 116), 16), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 117), 16));
    }
}
