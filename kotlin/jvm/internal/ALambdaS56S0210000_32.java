package kotlin.jvm.internal;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1582740rBF;
import X.C1636940saf;
import X.C1636950sag;
import X.C1637760sbz;
import X.C20936016pX;
import X.C274780Aj3;
import X.InterfaceC1582810rBM;
import X.InterfaceC20867216eR;
import X.InterfaceC21118017dn;
import android.animation.Animator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.live.revenue.common.RevBitmapTranslateUtils;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo;
import com.bytedance.android.livesdk.gift.model.SeriesTrayInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datalayer.GiftMVIMarketingUseCase;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputFunctionEnum;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputFunctionManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rank.setting.participate.ParticipateSettingDialog;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS56S0210000_32 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS56S0210000_32 aLambdaS56S0210000_32, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.together(new ALambdaS100S0110000_32((View) aLambdaS56S0210000_32.l1, aLambdaS56S0210000_32.z2, 6));
        quickAnimate.setOnEnd((Function0) aLambdaS56S0210000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS56S0210000_32 aLambdaS56S0210000_32, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        mutateExternal.LIZ(((GiftMVIMarketingUseCase) aLambdaS56S0210000_32.l1).LJIIIIZZ(), new Pair((IGiftMarketingInfo) aLambdaS56S0210000_32.l0, Boolean.valueOf(aLambdaS56S0210000_32.z2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS56S0210000_32 aLambdaS56S0210000_32, Object obj) {
        Bitmap bitmapLIZIZ;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            if (!aLambdaS56S0210000_32.z2 && !bitmap.isRecycled()) {
                bitmapLIZIZ = RevBitmapTranslateUtils.LIZ(bitmap);
            } else {
                bitmapLIZIZ = RevBitmapTranslateUtils.LIZIZ(bitmap);
            }
            if (bitmapLIZIZ != null && !bitmapLIZIZ.isRecycled()) {
                ImageView imageView = (ImageView) aLambdaS56S0210000_32.l0;
                if (imageView != null) {
                    imageView.setImageBitmap(bitmapLIZIZ);
                }
                ((NormalGiftCombViewV2) aLambdaS56S0210000_32.l1).invalidate();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS56S0210000_32 aLambdaS56S0210000_32, Object obj) {
        Bitmap bitmapLIZ;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            if (aLambdaS56S0210000_32.z2) {
                bitmapLIZ = RevBitmapTranslateUtils.LIZIZ(bitmap);
            } else {
                bitmapLIZ = RevBitmapTranslateUtils.LIZ(bitmap);
            }
            if (bitmapLIZ != null && !bitmapLIZ.isRecycled()) {
                ImageView imageView = (ImageView) aLambdaS56S0210000_32.l0;
                if (imageView != null) {
                    imageView.setImageBitmap(bitmapLIZ);
                }
                ((C1637760sbz) aLambdaS56S0210000_32.l1).invalidate();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS56S0210000_32 aLambdaS56S0210000_32, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (!aLambdaS56S0210000_32.z2) {
            View viewLJIILJJIL = ((NormalGiftCombViewV2) aLambdaS56S0210000_32.l1).LJIILJJIL(R.id.gqq);
            boolean z = false;
            if (viewLJIILJJIL != null && viewLJIILJJIL.getVisibility() == 0) {
                z = true;
            }
            NormalGiftCombViewV2 normalGiftCombViewV2 = (NormalGiftCombViewV2) aLambdaS56S0210000_32.l1;
            normalGiftCombViewV2.LJJIL(new ALambdaS306S0300000_32(normalGiftCombViewV2, (SeriesTrayInfo) aLambdaS56S0210000_32.l0, bitmap, 15), !z);
        } else {
            GiftIconMaskView giftIconMaskView = (GiftIconMaskView) ((NormalGiftCombViewV2) aLambdaS56S0210000_32.l1).LJIILJJIL(R.id.j0h);
            if (giftIconMaskView != null) {
                giftIconMaskView.LIZ(bitmap);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS56S0210000_32 aLambdaS56S0210000_32, Object obj) {
        String str;
        C1636940saf logger = ((ParticipateSettingDialog) aLambdaS56S0210000_32.l1).getLogger();
        C1636950sag item = (C1636950sag) aLambdaS56S0210000_32.l0;
        boolean z = !aLambdaS56S0210000_32.z2;
        logger.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        if (z) {
            str = "livesdk_ranklist_success_quit";
        } else {
            str = "livesdk_ranklist_success_involve";
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(logger.LIZ(item));
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS56S0210000_32 r7, java.lang.Object r8) {
        /*
            r3 = r8
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            r5 = 0
            if (r3 == 0) goto La7
            byte[] r0 = r3.getNinePatchChunk()
            if (r0 == 0) goto L4a
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r0)
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r1 = r1.order(r0)
            byte r0 = r1.get()
            if (r0 == 0) goto L4a
            r1.get()
            r1.get()
            r1.get()
            r1.getInt()
            r1.getInt()
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            int r0 = r1.getInt()
            r5.left = r0
            int r0 = r1.getInt()
            r5.right = r0
            int r0 = r1.getInt()
            r5.top = r0
            int r0 = r1.getInt()
            r5.bottom = r0
        L4a:
            if (r3 == 0) goto La7
            byte[] r0 = r3.getNinePatchChunk()
            if (r0 == 0) goto La7
            if (r5 == 0) goto La7
            android.graphics.drawable.NinePatchDrawable r1 = new android.graphics.drawable.NinePatchDrawable
            android.content.res.Resources r2 = X.C1621630sBy.LJIJI()
            byte[] r4 = r3.getNinePatchChunk()
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            boolean r0 = r7.z2
            r1.setAutoMirrored(r0)
            java.lang.Object r0 = r7.l1
            android.view.View r0 = (android.view.View) r0
            r0.setBackgroundDrawable(r1)
            boolean r0 = r7.z2
            if (r0 == 0) goto L97
            android.content.Context r0 = X.C1621630sBy.LJI()
            boolean r0 = X.C1639130seC.LIZ(r0)
            if (r0 == 0) goto L97
            java.lang.Object r4 = r7.l1
            android.view.View r4 = (android.view.View) r4
            int r3 = r5.right
            int r2 = r5.top
            int r1 = r5.left
            int r0 = r5.bottom
            r4.setPadding(r3, r2, r1, r0)
        L8b:
            java.lang.Object r0 = r7.l0
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            if (r0 == 0) goto L94
            r0.run()
        L94:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L97:
            java.lang.Object r4 = r7.l1
            android.view.View r4 = (android.view.View) r4
            int r3 = r5.left
            int r2 = r5.top
            int r1 = r5.right
            int r0 = r5.bottom
            r4.setPadding(r3, r2, r1, r0)
            goto L8b
        La7:
            java.lang.String r1 = "NinePatchUtil"
            if (r3 == 0) goto Lb1
            java.lang.String r0 = "downloaded bitmap is null."
            com.bytedance.android.live.core.log.ALogger.e(r1, r0)
            goto L94
        Lb1:
            java.lang.String r0 = "no ninepatch chunk found in bitmap."
            com.bytedance.android.live.core.log.ALogger.e(r1, r0)
            goto L94
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS56S0210000_32.invoke$0(kotlin.jvm.internal.ALambdaS56S0210000_32, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS56S0210000_32 aLambdaS56S0210000_32, Object obj) {
        String str;
        String str2;
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1582740rBF) aLambdaS56S0210000_32.l1).j = !aLambdaS56S0210000_32.z2;
        ((View) aLambdaS56S0210000_32.l0).setClickable(true);
        C1582740rBF c1582740rBF = (C1582740rBF) aLambdaS56S0210000_32.l1;
        InputFunctionManager inputFunctionManager = c1582740rBF.i;
        if (inputFunctionManager != null) {
            boolean z = c1582740rBF.j;
            if (!inputFunctionManager.h) {
                List<InterfaceC1582810rBM> list = inputFunctionManager.f;
                ArrayList arrayList = new ArrayList();
                Iterator it2 = ((ArrayList) list).iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((InterfaceC1582810rBM) next).LJIIIZ() == 1) {
                        arrayList.add(next);
                    }
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    InterfaceC1582810rBM interfaceC1582810rBM = (InterfaceC1582810rBM) it3.next();
                    interfaceC1582810rBM.LJIIJ(interfaceC1582810rBM.canShowRedDot(), true);
                }
                inputFunctionManager.h = true;
            }
            List<InterfaceC1582810rBM> list2 = inputFunctionManager.f;
            ArrayList arrayList2 = new ArrayList();
            Iterator it4 = ((ArrayList) list2).iterator();
            while (it4.hasNext()) {
                Object next2 = it4.next();
                if (((InterfaceC1582810rBM) next2).LJIIIZ() == 2) {
                    arrayList2.add(next2);
                }
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                InterfaceC1582810rBM interfaceC1582810rBM2 = (InterfaceC1582810rBM) it5.next();
                interfaceC1582810rBM2.LJIIJ(interfaceC1582810rBM2.canShowRedDot(), !z);
            }
            inputFunctionManager.LIZIZ();
            StringBuilder sb = new StringBuilder();
            int size = inputFunctionManager.g.size();
            List<InterfaceC1582810rBM> list3 = inputFunctionManager.f;
            ArrayList arrayList3 = new ArrayList();
            Iterator it6 = ((ArrayList) list3).iterator();
            while (it6.hasNext()) {
                Object next3 = it6.next();
                if (!inputFunctionManager.g.contains(next3)) {
                    arrayList3.add(next3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it7 = arrayList3.iterator();
            while (it7.hasNext()) {
                Object next4 = it7.next();
                InterfaceC1582810rBM interfaceC1582810rBM3 = (InterfaceC1582810rBM) next4;
                if (!z || interfaceC1582810rBM3.LJIIIZ() == 1) {
                    arrayList4.add(next4);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it8 = arrayList4.iterator();
            while (it8.hasNext()) {
                Object next5 = it8.next();
                if (((InterfaceC1582810rBM) next5).LIZ() != InputFunctionEnum.ChatInputCarrier_Audio) {
                    arrayList5.add(next5);
                }
            }
            Iterator it9 = arrayList5.iterator();
            while (it9.hasNext()) {
                InterfaceC1582810rBM interfaceC1582810rBM4 = (InterfaceC1582810rBM) it9.next();
                sb.append("|");
                sb.append(interfaceC1582810rBM4.LIZ().getLogValue());
                inputFunctionManager.g.add(interfaceC1582810rBM4);
            }
            List<InterfaceC1582810rBM> list4 = inputFunctionManager.f;
            ArrayList arrayList6 = new ArrayList();
            Iterator it10 = ((ArrayList) list4).iterator();
            while (it10.hasNext()) {
                Object next6 = it10.next();
                if (!inputFunctionManager.g.contains(next6)) {
                    arrayList6.add(next6);
                }
            }
            ArrayList arrayList7 = new ArrayList();
            Iterator it11 = arrayList6.iterator();
            while (it11.hasNext()) {
                Object next7 = it11.next();
                if (((InterfaceC1582810rBM) next7).LIZ() == InputFunctionEnum.ChatInputCarrier_Audio) {
                    arrayList7.add(next7);
                }
            }
            Iterator it12 = arrayList7.iterator();
            while (it12.hasNext()) {
                Object next8 = it12.next();
                sb.append("|");
                if (inputFunctionManager.a.LJIIZILJ() == 0) {
                    str2 = "voice";
                } else {
                    str2 = "voice_to_text";
                }
                sb.append(str2);
                inputFunctionManager.g.add(next8);
            }
            if (inputFunctionManager.g.size() != size) {
                if (sb.length() > 0) {
                    sb.deleteCharAt(0);
                }
                StringBuilder sb2 = new StringBuilder();
                List<InterfaceC1582810rBM> list5 = inputFunctionManager.f;
                ArrayList arrayList8 = new ArrayList();
                Iterator it13 = ((ArrayList) list5).iterator();
                while (it13.hasNext()) {
                    Object next9 = it13.next();
                    InterfaceC1582810rBM interfaceC1582810rBM5 = (InterfaceC1582810rBM) next9;
                    if (!z || interfaceC1582810rBM5.LJIIIZ() == 1) {
                        arrayList8.add(next9);
                    }
                }
                Iterator it14 = arrayList8.iterator();
                while (it14.hasNext()) {
                    InterfaceC1582810rBM interfaceC1582810rBM6 = (InterfaceC1582810rBM) it14.next();
                    if (interfaceC1582810rBM6.LJI()) {
                        sb2.append("|");
                        sb2.append(interfaceC1582810rBM6.LIZ().getLogValue());
                    }
                }
                if (sb2.length() > 0) {
                    sb2.deleteCharAt(0);
                }
                HashMap map = new HashMap();
                map.put("show_icon", sb.toString());
                if (z) {
                    str = "off";
                } else {
                    str = "on";
                }
                map.put("extend_mode", str);
                map.put("screen_type", "portrait");
                map.put("is_red_dot", sb2.toString());
                IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
                if (iInteractivityInjectService != null) {
                    iInteractivityInjectService.buildVsRoomLog(null, map);
                }
                MiddlewareLiveLogger.inst().sendLog("livesdk_comment_expansion_module_show", map, IRoom.class, C274780Aj3.class);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0210000_32(boolean z, NormalGiftCombViewV2 normalGiftCombViewV2, SeriesTrayInfo seriesTrayInfo, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = normalGiftCombViewV2;
        this.l0 = seriesTrayInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0210000_32(boolean z, ImageView imageView, C1637760sbz c1637760sbz, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l0 = imageView;
        this.l1 = c1637760sbz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0210000_32(boolean z, View view, Runnable runnable, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = view;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0210000_32(boolean z, ImageView imageView, NormalGiftCombViewV2 normalGiftCombViewV2, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l0 = imageView;
        this.l1 = normalGiftCombViewV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS56S0210000_32(Function0 function0, Function0<Unit> function02, View view, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = function0;
        this.l1 = function02;
        this.z2 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0210000_32(C1582740rBF c1582740rBF, boolean z, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1582740rBF;
        this.z2 = z;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0210000_32(ParticipateSettingDialog participateSettingDialog, C1636950sag c1636950sag, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = participateSettingDialog;
        this.l0 = c1636950sag;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0210000_32(GiftMVIMarketingUseCase giftMVIMarketingUseCase, IGiftMarketingInfo iGiftMarketingInfo, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = giftMVIMarketingUseCase;
        this.l0 = iGiftMarketingInfo;
        this.z2 = z;
    }
}
