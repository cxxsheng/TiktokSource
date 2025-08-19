package com.ss.android.ugc.aweme.shortvideo.edit.chapter.reedit;

import X.AbstractC2274651Dts;
import X.C13KM;
import X.C2273661DsH;
import X.InterfaceC709770Rm0;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterAsyncV2Experiment;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.root.ChapterParentScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class ChapterReeditDownloadScene$initAction$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public ChapterReeditDownloadScene$initAction$1(Object obj) {
        super(0, obj, ChapterReeditDownloadScene.class, "openEditRootScene", "openEditRootScene()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        final ChapterReeditDownloadScene chapterReeditDownloadScene = (ChapterReeditDownloadScene) this.receiver;
        Activity activity = chapterReeditDownloadScene.getActivity();
        if (activity != null) {
            C2273661DsH c2273661DsHLIZIZ = C13KM.LIZIZ(activity, AbstractC2274651Dts.class);
            c2273661DsHLIZIZ.LIZJ = R.id.wg1;
            c2273661DsHLIZIZ.LJ = new InterfaceC709770Rm0() { // from class: X.0TrC
                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    if (SmartChapterAsyncV2Experiment.LIZ()) {
                        return new ChapterParentScene(chapterReeditDownloadScene.a);
                    }
                    return new C1897930zNc(chapterReeditDownloadScene.a);
                }
            };
            c2273661DsHLIZIZ.LJFF = "ChapterReeditTag";
            c2273661DsHLIZIZ.LIZLLL = false;
            c2273661DsHLIZIZ.LIZ();
        }
    }
}
