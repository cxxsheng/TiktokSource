package com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.floater.panel;

import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONException;

/* loaded from: classes38.dex */
public /* synthetic */ class StandardFloaterPanel$onBindData$1 extends FunctionReferenceImpl implements Function1<SkyEyeParam, Unit> {
    public StandardFloaterPanel$onBindData$1(Object obj) {
        super(1, obj, StandardFloaterPanel.class, "handleLinkClick", "handleLinkClick(Lcom/ss/android/ugc/aweme/im/security/detectors/skyeye/model/SkyEyeParam;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SkyEyeParam skyEyeParam) throws JSONException {
        invoke2(skyEyeParam);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke2(com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeParam r15) throws org.json.JSONException {
        /*
            r14 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.Object r5 = r14.receiver
            X.15KN r5 = (X.C15KN) r5
            r5.getClass()
            X.15KM r3 = r5.LIZIZ
            r2 = 0
            if (r3 == 0) goto La6
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig r0 = r3.LJ
            if (r0 == 0) goto La6
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto La6
            java.util.Iterator r4 = r0.iterator()
        L1f:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto La4
            java.lang.Object r12 = r4.next()
            r1 = r12
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig r1 = (com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig) r1
            if (r1 == 0) goto L1f
            java.lang.Integer r0 = r1.LIZ()
            if (r0 == 0) goto L1f
            java.lang.Integer r1 = r1.LIZ()
            java.lang.Integer r0 = r15.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1f
        L42:
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig r12 = (com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig) r12
            if (r12 == 0) goto La7
            android.app.Activity r6 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            java.lang.String r7 = r3.LIZ
            java.lang.String r8 = r3.LIZIZ
            long r9 = r3.LIZJ
            java.lang.String r11 = r3.LIZLLL
            java.lang.String r13 = "floater"
            X.C20543415Kb.LIZ(r6, r7, r8, r9, r11, r12, r13)
            r5.LIZ()
        L5a:
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            X.15KM r0 = r5.LIZIZ
            if (r0 == 0) goto L67
            java.lang.String r1 = r0.LIZIZ
            if (r1 != 0) goto L69
        L67:
            java.lang.String r1 = ""
        L69:
            java.lang.String r0 = "toast_code"
            r4.put(r0, r1)
            java.lang.String r1 = "config_id"
            int r0 = r5.LIZIZ()
            r4.put(r1, r0)
            java.lang.String r1 = "ui_type"
            int r0 = r5.LIZJ()
            r4.put(r1, r0)
            java.lang.String r1 = "action_type"
            java.lang.String r0 = "click_link"
            r4.put(r1, r0)
            if (r12 == 0) goto L9f
            java.lang.String r1 = "next_dialog"
        L8b:
            java.lang.String r0 = "link_type"
            r4.put(r0, r1)
            if (r3 == 0) goto L94
            java.lang.String r2 = r3.LIZLLL
        L94:
            java.lang.String r0 = "skyeye_extra"
            r4.put(r0, r2)
            java.lang.String r0 = "im_warning_global_floater"
            X.C1866710yZG.LJI(r0, r4)
        L9e:
            return
        L9f:
            java.lang.String r1 = X.C11A4.LIZIZ(r15)
            goto L8b
        La4:
            r12 = r2
            goto L42
        La6:
            r12 = r2
        La7:
            java.lang.String r0 = r15.LIZIZ()
            if (r0 == 0) goto L9e
            int r0 = r0.length()
            if (r0 == 0) goto L9e
            java.lang.String r1 = r15.LIZIZ()
            java.lang.String r0 = "sky_eye"
            X.C1726060uuP.LIZIZ(r1, r0)
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.floater.panel.StandardFloaterPanel$onBindData$1.invoke2(com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeParam):void");
    }
}
