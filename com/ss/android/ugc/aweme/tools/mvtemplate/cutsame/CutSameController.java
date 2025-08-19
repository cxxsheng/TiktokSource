package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame;

import X.C0LAZ;
import X.C1098780eaf;
import X.C1112560ewt;
import X.C1300104w8;
import X.C1386110m46;
import X.C1386130m48;
import X.C432630Gr4;
import X.C433190Gry;
import X.C619602Nb;
import X.C706770RhA;
import X.InterfaceC1098770eae;
import X.InterfaceC1386040m3z;
import X.InterfaceC432780GrJ;
import X.InterfaceC672930QKy;
import X.InterfaceC679930Qey;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import cn.everphohto.template_base.widget.DmtCancelableProgressDialog;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.extra.CutSameCompressExtraData;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData;
import com.ss.android.ugc.aweme.property.CusameLoopFillingSlotTemplate;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.MediaItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes19.dex */
public final class CutSameController implements InterfaceC672930QKy {
    public final Activity LIZ;
    public CutSource LIZIZ;
    public String LIZJ;
    public C1112560ewt LJFF;
    public final C1386130m48 LJI;
    public DmtCancelableProgressDialog LJIIIIZZ;
    public InterfaceC679930Qey LJIIIZ;
    public String LIZLLL = "LV";
    public String LJ = "";
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(525));

    public final ArrayList<String> LJIIIIZZ() {
        C1112560ewt c1112560ewt = this.LJFF;
        if (c1112560ewt == null) {
            return null;
        }
        Intrinsics.checkNotNull(c1112560ewt);
        ArrayList<MediaItem> arrayList = c1112560ewt.LIZIZ;
        if (C619602Nb.LIZ(arrayList)) {
            return null;
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        Intrinsics.checkNotNull(arrayList);
        Iterator<MediaItem> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().q);
        }
        return arrayList2;
    }

    @Override // X.InterfaceC672930QKy
    public final ArrayList<CutSameVideoImageExtraData> LIZ() {
        ArrayList<MediaItem> arrayList;
        C1112560ewt c1112560ewt = this.LJFF;
        if (c1112560ewt != null) {
            arrayList = c1112560ewt.LIZ;
        } else {
            arrayList = null;
        }
        if (C619602Nb.LIZ(arrayList)) {
            return null;
        }
        ArrayList<CutSameVideoImageExtraData> arrayList2 = new ArrayList<>();
        C1112560ewt c1112560ewt2 = this.LJFF;
        Intrinsics.checkNotNull(c1112560ewt2);
        Iterator<MediaItem> it = c1112560ewt2.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            MediaItem next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            MediaItem mediaItem = next;
            arrayList2.add(new CutSameVideoImageExtraData(mediaItem.h, false, mediaItem.k, null, false, 28));
        }
        return arrayList2;
    }

    public final void LJII() {
        CutSameGamePlayEffectHelper cutSameGamePlayEffectHelper = (CutSameGamePlayEffectHelper) this.LJII.getValue();
        PthreadTimer pthreadTimer = cutSameGamePlayEffectHelper.LIZIZ;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        cutSameGamePlayEffectHelper.LIZIZ = null;
        Iterator it = ((ArrayList) cutSameGamePlayEffectHelper.LJ).iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
        }
        ((ArrayList) cutSameGamePlayEffectHelper.LJ).clear();
        for (Map.Entry entry : ((LinkedHashMap) C1098780eaf.LIZ).entrySet()) {
            InterfaceC1098770eae interfaceC1098770eae = (InterfaceC1098770eae) entry.getValue();
            if (interfaceC1098770eae != null) {
                interfaceC1098770eae.cancel();
            }
            InterfaceC1098770eae interfaceC1098770eae2 = (InterfaceC1098770eae) entry.getValue();
            if (interfaceC1098770eae2 != null) {
                interfaceC1098770eae2.destroy();
            }
        }
        if (CusameLoopFillingSlotTemplate.LIZ(this.LJ)) {
            InterfaceC679930Qey interfaceC679930Qey = this.LJIIIZ;
            if (interfaceC679930Qey != null) {
                interfaceC679930Qey.dismiss();
                return;
            }
            return;
        }
        C0LAZ.LIZ(this.LJIIIIZZ);
    }

    @Override // X.InterfaceC672930QKy
    public final void LIZIZ(Activity activity) {
        InterfaceC432780GrJ interfaceC432780GrJ = C432630Gr4.LIZIZ;
        if (interfaceC432780GrJ == null) {
            CutSameThemeUtils.LIZ.getClass();
            CutSameThemeUtils.LJ(activity);
        } else {
            interfaceC432780GrJ.LIZIZ(activity);
        }
    }

    public CutSameController(Activity activity) {
        this.LIZ = activity;
        if (activity != null && !activity.isFinishing()) {
            C1386130m48 c1386130m48 = new C1386130m48();
            C1386110m46 c1386110m46 = c1386130m48.LIZ;
            c1386110m46.LIZIZ = 2000L;
            c1386110m46.LJ = true;
            this.LJI = c1386130m48;
        }
    }

    @Override // X.InterfaceC672930QKy
    public final void LJFF(Intent intent) {
        ArrayList<MediaItem> arrayList;
        C1112560ewt c1112560ewt = this.LJFF;
        ArrayList<MediaItem> arrayList2 = null;
        if (c1112560ewt != null) {
            arrayList = c1112560ewt.LIZ;
        } else {
            arrayList = null;
        }
        if (!C619602Nb.LIZ(arrayList)) {
            C1112560ewt c1112560ewt2 = this.LJFF;
            if (c1112560ewt2 != null) {
                arrayList2 = c1112560ewt2.LIZ;
            }
            intent.putParcelableArrayListExtra("key_cutsame_data", arrayList2);
        }
        intent.putExtra("arg_cut_source", this.LIZIZ);
        new CutSameReporter().LIZ(intent);
        intent.putExtra("zip_md5", this.LIZJ);
        intent.putExtra("template_type", this.LIZLLL);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0177  */
    @Override // X.InterfaceC672930QKy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle LIZJ(android.content.Intent r13) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController.LIZJ(android.content.Intent):android.os.Bundle");
    }

    @Override // X.InterfaceC672930QKy
    public final void LIZLLL(View view, String videoDuration) {
        Activity activity;
        Intrinsics.checkNotNullParameter(videoDuration, "videoDuration");
        C1386130m48 c1386130m48 = this.LJI;
        if (c1386130m48 != null && view != null && view.getParent() != null && (activity = this.LIZ) != null && !activity.isFinishing()) {
            Activity activity2 = this.LIZ;
            C1386110m46 c1386110m46 = c1386130m48.LIZ;
            c1386110m46.LJIIL = videoDuration;
            c1386110m46.LJI = 0;
            c1386110m46.LJIIIIZZ = 0.0f;
            c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2, R.color.__res_0x7f061c05));
            InterfaceC1386040m3z interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activity2, 1201, c1386130m48);
            interfaceC1386040m3zLIZ.LIZIZ(view, 48, true, new Rect());
            int i = (int) ((r3.left / this.LIZ.getResources().getDisplayMetrics().density) + 0.5f);
            int i2 = (int) ((r3.right / this.LIZ.getResources().getDisplayMetrics().density) + 0.5f);
            int iLJIIIZ = (int) ((C706770RhA.LJIIIZ(r2) / this.LIZ.getResources().getDisplayMetrics().density) + 0.5f);
            if (i < 9) {
                float fLIZ = C1300104w8.LIZ(this.LIZ, 9 - i);
                Activity activity3 = this.LIZ;
                C1386110m46 c1386110m462 = c1386130m48.LIZ;
                c1386110m462.LJI = (int) fLIZ;
                c1386110m462.LJIIIIZZ = -fLIZ;
                interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activity3, 1201, c1386130m48);
            } else {
                if (i2 > iLJIIIZ - 9) {
                    float fLIZ2 = C1300104w8.LIZ(this.LIZ, r2 - i2);
                    Activity activity4 = this.LIZ;
                    C1386110m46 c1386110m463 = c1386130m48.LIZ;
                    c1386110m463.LJI = (int) fLIZ2;
                    c1386110m463.LJIIIIZZ = -fLIZ2;
                    interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activity4, 1201, c1386130m48);
                }
            }
            interfaceC1386040m3zLIZ.LJIILIIL(view, 48, true);
        }
    }

    public static void LJI(int i, int i2, Bundle bundle) {
        bundle.putInt("key_media_select_min_count", i);
        bundle.putInt("key_media_select_max_count", i2);
        bundle.putInt("key_support_flag", 10);
        bundle.putInt("key_choose_scene", 5);
        bundle.putBoolean("key_album_support_live_photo", false);
        bundle.putBoolean("key_album_add_live_photo_tab", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIZ(X.C1112560ewt r17, kotlin.jvm.functions.Function1<? super X.C1112560ewt, kotlin.Unit> r18, kotlin.jvm.functions.Function1<? super X.C1112560ewt, kotlin.Unit> r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            r16 = this;
            r2 = r17
            r8 = r20
            r3 = r18
            r4 = r19
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController$serverProcess$1
            r1 = r16
            if (r0 == 0) goto Lac
            r7 = r8
            com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController$serverProcess$1 r7 = (com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController$serverProcess$1) r7
            int r6 = r7.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r6 & r5
            if (r0 == 0) goto Lac
            int r6 = r6 - r5
            r7.label = r6
        L1c:
            java.lang.Object r8 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 2
            r9 = 1
            r15 = 0
            if (r0 == 0) goto L47
            if (r0 == r9) goto L33
            if (r0 != r5) goto Lb3
            kotlin.ResultKt.throwOnFailure(r8)
        L30:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L33:
            java.lang.Object r4 = r7.L$3
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            java.lang.Object r3 = r7.L$2
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            java.lang.Object r2 = r7.L$1
            X.0ewt r2 = (X.C1112560ewt) r2
            java.lang.Object r1 = r7.L$0
            com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController r1 = (com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8c
        L47:
            kotlin.ResultKt.throwOnFailure(r8)
            if (r2 != 0) goto L54
            if (r3 == 0) goto L51
            r3.invoke(r15)
        L51:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L54:
            kotlin.Lazy r0 = r1.LJII
            java.lang.Object r12 = r0.getValue()
            com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameGamePlayEffectHelper r12 = (com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameGamePlayEffectHelper) r12
            java.lang.String r14 = r1.LJ
            java.util.ArrayList<com.ss.android.ugc.cut_ui.MediaItem> r10 = r2.LIZ
            kotlin.jvm.internal.ALambdaS909S0100000_25 r13 = new kotlin.jvm.internal.ALambdaS909S0100000_25
            r0 = 221(0xdd, float:3.1E-43)
            r13.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS856S0100000_25 r11 = new kotlin.jvm.internal.ALambdaS856S0100000_25
            r0 = 376(0x178, float:5.27E-43)
            r11.<init>(r1, r0)
            r7.L$0 = r1
            r7.L$1 = r2
            r7.L$2 = r3
            r7.L$3 = r4
            r7.label = r9
            r12.getClass()
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameGamePlayEffectHelper$waitForGamePlay$2 r9 = new com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameGamePlayEffectHelper$waitForGamePlay$2
            r9.<init>(r10, r11, r12, r13, r14, r15)
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r0, r9, r7)
            if (r8 != r6) goto L8b
            return r6
        L8b:
            r1 = r1
        L8c:
            X.0USa r8 = (X.C776690USa) r8
            kotlinx.coroutines.android.HandlerDispatcher r0 = X.C0MDO.LIZ
            com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController$serverProcess$4$1 r9 = new com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController$serverProcess$4$1
            r14 = r4
            r15 = r15
            r12 = r8
            r13 = r3
            r10 = r1
            r11 = r2
            r9.<init>(r10, r11, r12, r13, r14, r15)
            r7.L$0 = r15
            r7.L$1 = r15
            r7.L$2 = r15
            r7.L$3 = r15
            r7.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r9, r7)
            if (r0 != r6) goto L30
            return r6
        Lac:
            com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController$serverProcess$1 r7 = new com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController$serverProcess$1
            r7.<init>(r1, r8)
            goto L1c
        Lb3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController.LJIIIZ(X.0ewt, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC672930QKy
    public final void LJ(Intent intent, Activity activity, int i, int i2, CutSameCompressExtraData cutSameCompressExtraData, List list) {
        ToolsLogUtil.d(C433190Gry.LIZIZ, "CutSameController_", "handleCutSameCompressIntent start");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new CutSameController$handleCutSameCompressIntent$1(intent, this, activity, i, i2, cutSameCompressExtraData, list, null), 3, null);
    }
}
