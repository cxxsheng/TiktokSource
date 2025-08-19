package com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.evaluatorv2;

import X.C02AX;
import X.C19948612uf;
import X.C587802Av;
import X.C595102Dq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.ContentScoreEvaluatorV2Config;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.ContentScoreEvaluatorV3Config;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ContentScoreEvaluatorV2 implements IContentEvaluatorV2 {
    public static ContentScoreEvaluatorV2 LIZIZ() {
        return new ContentScoreEvaluatorV2();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2
    public final boolean handle(String scene, String name) {
        Object next;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(name, "name");
        C587802Av[] c587802AvArr = (C587802Av[]) ContentScoreEvaluatorV2Config.LIZIZ.getValue();
        int length = c587802AvArr.length;
        int i = 0;
        while (true) {
            C587802Av c587802AvCreateFailure = null;
            if (i < length) {
                if (StringsKt__StringsJVMKt.equals(name, c587802AvArr[i].LIZIZ(), true)) {
                    break;
                }
                i++;
            } else {
                Map<String, C587802Av> mapLIZ = ((C02AX) ContentScoreEvaluatorV3Config.LIZIZ.getValue()).LIZ();
                try {
                    Iterator<T> it = mapLIZ.keySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (StringsKt__StringsJVMKt.equals(name, (String) next, true)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    String str = (String) next;
                    if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                        c587802AvCreateFailure = mapLIZ.get(str);
                    }
                    Result.m1866constructorimpl(c587802AvCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.eva.evaluatorv2.ContentScoreEvaluatorV2", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    c587802AvCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(c587802AvCreateFailure);
                }
                if (Result.m1872isFailureimpl(c587802AvCreateFailure) || c587802AvCreateFailure == null) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2
    public final float LIZ(Aweme aweme, String scene, String paramsName) throws JSONException {
        Object obj;
        C587802Av c587802Av;
        Number numberValueOf;
        Object objCreateFailure;
        Object next;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(paramsName, "paramsName");
        C587802Av[] c587802AvArr = (C587802Av[]) ContentScoreEvaluatorV2Config.LIZIZ.getValue();
        int length = c587802AvArr.length;
        int i = 0;
        while (true) {
            obj = null;
            if (i < length) {
                c587802Av = c587802AvArr[i];
                if (StringsKt__StringsJVMKt.equals(paramsName, c587802Av.LIZIZ(), true)) {
                    break;
                }
                i++;
            } else {
                c587802Av = null;
                break;
            }
        }
        if (c587802Av == null) {
            Map<String, C587802Av> mapLIZ = ((C02AX) ContentScoreEvaluatorV3Config.LIZIZ.getValue()).LIZ();
            try {
                Iterator<T> it = mapLIZ.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (StringsKt__StringsJVMKt.equals(paramsName, (String) next, true)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                String str = (String) next;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    objCreateFailure = (C587802Av) mapLIZ.get(str);
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.eva.evaluatorv2.ContentScoreEvaluatorV2", "evaluate", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            c587802Av = (C587802Av) obj;
            if (c587802Av == null) {
                return 0.0f;
            }
        }
        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL(c587802Av.LIZLLL());
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("awemeId", aweme.getAid());
        jSONObject.putOpt("type", c587802Av.LJ());
        jSONObject.putOpt("awemeObj", aweme);
        if (c19948612ufLJIIL == null || (numberValueOf = c19948612ufLJIIL.LJII(c587802Av.LIZ(), 0, jSONObject)) == null) {
            numberValueOf = Float.valueOf(0.0f);
        }
        return numberValueOf.floatValue();
    }
}
