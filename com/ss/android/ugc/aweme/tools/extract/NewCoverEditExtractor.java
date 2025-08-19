package com.ss.android.ugc.aweme.tools.extract;

import X.C0TRS;
import X.C0TU4;
import X.C0TUA;
import X.C758310Ti6;
import Y.AActionS71S1200000_18;
import Y.AConsumerS105S0100000_18;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class NewCoverEditExtractor extends C0TU4 {
    public final NleCoverEditDraftModel LJFF;
    public final ExtractFramesModel LJI;
    public final String LJII;

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_new_cover_edit";
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        return null;
    }

    @Override // X.C0TU4
    public final void LJI(C0TUA listener) {
        String previewCoverOriginPath;
        String extractFramesDir;
        File[] fileArrListFiles;
        CoverClipParams coverClipParams;
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.LJI(listener);
        if (!C0TU4.LIZJ()) {
            listener.LIZ(false);
            LJII();
            LJFF();
            return;
        }
        NleCoverEditDraftModel nleCoverEditDraftModel = this.LJFF;
        if (nleCoverEditDraftModel == null || (coverClipParams = nleCoverEditDraftModel.getCoverClipParams()) == null || (previewCoverOriginPath = coverClipParams.getPreviewCoverOriginPath()) == null) {
            previewCoverOriginPath = "";
        }
        NleCoverEditDraftModel nleCoverEditDraftModel2 = this.LJFF;
        if (nleCoverEditDraftModel2 != null && C758310Ti6.LIZ(nleCoverEditDraftModel2) && FileUtils.LIZJ(previewCoverOriginPath)) {
            try {
                ExtractFramesModel extractFramesModel = this.LJI;
                if (extractFramesModel != null && (extractFramesDir = extractFramesModel.getExtractFramesDir()) != null && extractFramesDir.length() != 0) {
                    File file = new File(extractFramesDir);
                    if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
                        for (File file2 : fileArrListFiles) {
                            arrayList.add(file2.getAbsolutePath());
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            String str = (String) next;
                            Intrinsics.checkNotNull(str);
                            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "new_cover_edit", false, 2, (Object) null)) {
                                arrayList2.add(next);
                            }
                        }
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            FileUtils.LJIJI((String) it2.next());
                        }
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.new100", "st", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            Observable.empty().subscribeOn(Schedulers.io()).subscribe(new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(186), 43), new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(listener, this, 117), 43), new AActionS71S1200000_18(this, listener, previewCoverOriginPath, 1));
            return;
        }
        listener.LIZ(false);
        LJII();
        LJFF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewCoverEditExtractor(Application application, NleCoverEditDraftModel nleCoverEditDraftModel, ExtractFramesModel extractFramesModel) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.LJFF = nleCoverEditDraftModel;
        this.LJI = extractFramesModel;
        String newCoverEditDir = this.LIZIZ.LIZIZ;
        this.LJII = newCoverEditDir;
        Intrinsics.checkNotNullExpressionValue(newCoverEditDir, "newCoverEditDir");
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (!StringsKt__StringsJVMKt.endsWith$default(newCoverEditDir, separator, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(newCoverEditDir);
            sb.append(separator);
            this.LJII = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJII);
        sb2.append("new_cover_edit");
        String strRelease = StringBuilderCache.release(sb2);
        this.LJII = strRelease;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(separator);
        String strRelease2 = StringBuilderCache.release(sb3);
        this.LJII = strRelease2;
        new File(strRelease2).mkdirs();
    }
}
