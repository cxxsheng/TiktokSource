package com.ss.android.ugc.aweme.shortvideo.recordcontrol;

import X.C0R1H;
import X.C0RHL;
import X.C0RJF;
import X.C0RVB;
import X.C0RW2;
import X.C0RW8;
import X.C2325508x8;
import X.C319410CXg;
import X.C701330RWe;
import X.C705760RfX;
import X.C705770RfY;
import X.InterfaceC687550QrG;
import X.InterfaceC700130RRo;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyBuriedInfo;
import com.ss.android.ugc.aweme.dependence.beauty.data.ComposerBeautyBuriedInfoCopy;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class RecordControlMob {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x079b  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x07c2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x07f0  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x085c  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x087e  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0902  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0911  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0954  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0967  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x097b  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0984  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x099f  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x09b6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x09d3  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x09fb  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0a31  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0a7a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0ad6  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0b0c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0b1a  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0b36 A[LOOP:1: B:469:0x0b30->B:471:0x0b36, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0b55  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0b59  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0b60  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0b63  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0b67  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0b6e  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0b7f  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0b82  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0b85  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0b9d A[PHI: r35
      0x0b9d: PHI (r35v3 X.0TM6) = (r35v0 X.0TM6), (r35v5 X.0TM6) binds: [B:491:0x0b9b, B:324:0x07e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0baa  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0bc2  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0bd9  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0be8  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0bfa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0c10 A[LOOP:2: B:510:0x0c0a->B:512:0x0c10, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0c28  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0c3c  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0c43  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0c5d  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0c89  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0cb6  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0cd1  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0cf1  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0cfe  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0d01  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02e6 A[LOOP:0: B:83:0x02e0->B:85:0x02e6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0331  */
    /* JADX WARN: Type inference failed for: r0v408, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(androidx.fragment.app.FragmentActivity r40, com.bytedance.objectcontainer.ObjectContainer r41, X.C0R0T r42) {
        /*
            Method dump skipped, instructions count: 3339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlMob.LJI(androidx.fragment.app.FragmentActivity, com.bytedance.objectcontainer.ObjectContainer, X.0R0T):void");
    }

    public static ComposerBeautyBuriedInfo LIZ(ComposerBeautyBuriedInfoCopy composerBeautyBuriedInfoCopy) {
        if (composerBeautyBuriedInfoCopy == null) {
            return null;
        }
        return (ComposerBeautyBuriedInfo) C2325508x8.LIZ(C2325508x8.LIZJ(composerBeautyBuriedInfoCopy), ComposerBeautyBuriedInfo.class);
    }

    public static C705760RfX LIZIZ(C705770RfY c705770RfY) {
        if (c705770RfY == null) {
            return null;
        }
        return (C705760RfX) C2325508x8.LIZ(C2325508x8.LIZJ(c705770RfY), C705760RfX.class);
    }

    public static String LIZLLL(ShortVideoContext shortVideoContext, Effect effect) {
        if (!C701330RWe.LJJIZ(shortVideoContext, effect) && !C701330RWe.LJJIL(shortVideoContext, effect)) {
            if (!TextUtils.isEmpty(FaceStickerBean.sSlideCurrentEffectId) && Intrinsics.areEqual(effect.getEffectId(), FaceStickerBean.sSlideCurrentEffectId)) {
                return "slide_bar";
            }
            if (!TextUtils.isEmpty(FaceStickerBean.sDefaultCurrentEffectId) && Intrinsics.areEqual(effect.getEffectId(), FaceStickerBean.sDefaultCurrentEffectId)) {
                return "";
            }
            return "main_panel";
        }
        return "inspiration";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJFF(EventMapBuilder eventMapBuilder, C0RHL c0rhl) {
        FaceStickerBean currentSticker;
        C0RW2 c0rw2;
        Integer numValueOf;
        C0RVB c0rvbStickerChanges;
        C0RW8 c0rw8LJIILIIL;
        C0RVB c0rvbStickerChanges2;
        MutableLiveData mutableLiveDataLJIIJJI;
        if (c0rhl != null && (currentSticker = c0rhl.getCurrentSticker()) != null) {
            InterfaceC700130RRo interfaceC700130RRoB = c0rhl.B();
            C319410CXg c319410CXg = null;
            if (interfaceC700130RRoB != null && (c0rvbStickerChanges2 = interfaceC700130RRoB.stickerChanges()) != null && (mutableLiveDataLJIIJJI = c0rvbStickerChanges2.LJIIJJI()) != null) {
                c0rw2 = (C0RW2) mutableLiveDataLJIIJJI.getValue();
            } else {
                c0rw2 = null;
            }
            InterfaceC700130RRo interfaceC700130RRoB2 = c0rhl.B();
            if (interfaceC700130RRoB2 != null && (c0rvbStickerChanges = interfaceC700130RRoB2.stickerChanges()) != null && (c0rw8LJIILIIL = c0rvbStickerChanges.LJIILIIL()) != null) {
                c319410CXg = (C319410CXg) c0rw8LJIILIIL.getValue();
            }
            int i = 1;
            if ((c0rw2 != null && c0rw2.LIZLLL) || Intrinsics.areEqual(currentSticker, FaceStickerBean.NONE)) {
                return;
            }
            if (c319410CXg != null && (numValueOf = Integer.valueOf(c319410CXg.LIZ)) != null && numValueOf.intValue() >= 0) {
                eventMapBuilder.appendParam("prop_tab_order", numValueOf.intValue());
            }
            if (c0rw2 != null) {
                i = c0rw2.LIZJ;
            }
            eventMapBuilder.appendParam("prop_impr_position", i);
        }
    }

    public static void LJ(ObjectContainer diContainer, String errorType, long j) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Object objLJII = diContainer.LJII(null, InterfaceC687550QrG.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        CameraComponentModel cameraComponentModelVD0 = ((C0R1H) objLJII).vD0();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(PushMessageHelper.ERROR_TYPE, errorType);
            jSONObject.put("error_duration", j);
            jSONObject.put("segment_count", cameraComponentModelVD0.g.size());
            File fileCv = cameraComponentModelVD0.j.cv();
            Intrinsics.checkNotNullExpressionValue(fileCv, "getRecordingDirectory(...)");
            if (fileCv.isDirectory()) {
                jSONObject.put("file_path", C0RJF.LIZ(fileCv.list()));
            }
            TerminalMonitor.monitorDuration("aweme_draft_edit_error", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.rec12.rec63", "mdreder", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r9, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r10, com.ss.android.ugc.effectmanager.effect.model.Effect r11) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlMob.LIZJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext, com.ss.android.ugc.effectmanager.effect.model.Effect):void");
    }
}
