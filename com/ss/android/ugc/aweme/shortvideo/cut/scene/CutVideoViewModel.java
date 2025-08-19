package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import X.C1900810zSG;
import X.C1AM8;
import android.text.TextUtils;
import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CutVideoViewModel extends BaseJediViewModel<CutVideoState> {
    public C1AM8 a;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new CutVideoState(null, null);
    }

    public final C1AM8 dl1() {
        C1AM8 c1am8 = this.a;
        if (c1am8 != null) {
            return c1am8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cutVideoModel");
        return null;
    }

    public final boolean fl1() {
        if (dl1().LIZ.size() > 1) {
            return true;
        }
        return false;
    }

    public final void gl1() {
        setState(AFLambdaS371S0000000_16.get$arr$(BuildConfig.VERSION_CODE));
    }

    public final boolean el1() {
        if (dl1().LJI || dl1().LJFF != null || !TextUtils.isEmpty(dl1().LJ)) {
            return true;
        }
        return false;
    }

    public final boolean cl1() {
        String shootWay;
        String shootWay2;
        EditReportModel editReportModel = dl1().LJJIIJ;
        String shootWay3 = null;
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        if (!Intrinsics.areEqual("system_upload", shootWay)) {
            EditReportModel editReportModel2 = dl1().LJJIIJ;
            if (editReportModel2 != null) {
                shootWay2 = editReportModel2.getShootWay();
            } else {
                shootWay2 = null;
            }
            if (!Intrinsics.areEqual("lv_sync", shootWay2)) {
                EditReportModel editReportModel3 = dl1().LJJIIJ;
                if (editReportModel3 != null) {
                    shootWay3 = editReportModel3.getShootWay();
                }
                if (!Intrinsics.areEqual("third_party", shootWay3)) {
                    return C1900810zSG.LIZJ;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
