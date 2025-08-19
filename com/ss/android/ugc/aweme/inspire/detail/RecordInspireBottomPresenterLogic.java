package com.ss.android.ugc.aweme.inspire.detail;

import X.C0G9Z;
import X.C0GHO;
import X.C0GIK;
import X.C0GOK;
import X.C0GU1;
import X.C1G59;
import X.C2268221DjV;
import X.C417570GIu;
import X.C424330Gdg;
import X.C424420Gdp;
import X.C676260QXt;
import X.C677850Qbc;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService;
import com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.setting.InspirationTabAllMaterialsSupportCollection;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS0S1410000_9;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes2.dex */
public final class RecordInspireBottomPresenterLogic {
    public View LIZ;
    public SmartCircleImageView LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;
    public View LJFF;
    public ImageView LJI;
    public ImageView LJII;
    public ImageView LJIIIIZZ;
    public DuxTextView LJIIIZ;
    public DuxTextView LJIIJ;
    public FragmentActivity LJIIJJI;
    public AiPortraitModelListResponse LJIIL;
    public String LJIILJJIL;
    public boolean LJIILIIL = true;
    public final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(309));
    public final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(307));

    public static RecordConfig LJFF(String str) {
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.enterFrom(str);
        String str2 = C424420Gdp.LIZ.LIZ;
        if (str2 == null) {
            str2 = "record_inspire_detail";
        }
        builder.shootWay(str2);
        String str3 = C424420Gdp.LIZ.LIZJ;
        if (str3 == null) {
            str3 = "record_inspire_detail";
        }
        builder.shootEnterFrom(str3);
        builder.shootPreviousPage("record_inspire_detail");
        return builder.build();
    }

    public static String LJIIJ(TmpMaterialDetail tmpMaterialDetail) {
        int type = tmpMaterialDetail.getType();
        if (type != InspirationMaterialType.VideoTemplatePixel.getType() && type != InspirationMaterialType.ImageTemplate.getType()) {
            if (type != InspirationMaterialType.VideoTemplateVimo.getType() && type != InspirationMaterialType.UlikeVimoTemplate.getType()) {
                if (type == InspirationMaterialType.UlikeTemplate.getType()) {
                    return "jianying";
                }
                return "mv";
            }
            return "jianying_mv";
        }
        return "pixel_mv";
    }

    public static String LJIIJJI(TmpMaterialDetail tmpMaterialDetail) {
        int type = tmpMaterialDetail.getType();
        if (type == InspirationMaterialType.VideoTemplatePixel.getType()) {
            return "xiangsu_mv";
        }
        if (type == InspirationMaterialType.ImageTemplate.getType()) {
            return "pic_xiangsu_mv";
        }
        if (type != InspirationMaterialType.VideoTemplateVimo.getType() && type != InspirationMaterialType.UlikeVimoTemplate.getType() && type != InspirationMaterialType.UlikeTemplate.getType() && type != InspirationMaterialType.VideoTemplateXingTu.getType()) {
            return "";
        }
        return "jianying_mv";
    }

    public final void LJIIL(boolean z) {
        FragmentActivity fragmentActivity;
        int i;
        if (InspirationTabAllMaterialsSupportCollection.getEnable() && (fragmentActivity = this.LJIIJJI) != null) {
            C677850Qbc c677850Qbc = new C677850Qbc();
            if (z) {
                i = R.string.__res_0x7f117405;
            } else {
                i = R.string.__res_0x7f117403;
            }
            c677850Qbc.LIZ.LIZ = fragmentActivity.getString(i);
            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(fragmentActivity, c677850Qbc).show();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoraMultiPortraitChangeEvent eventType is ");
        sb.append(event.LIZ);
        C1G59.LJIILJJIL(c0gik, "RecordInspireBottomPresenterLogic", StringBuilderCache.release(sb));
        if (event instanceof C417570GIu) {
            this.LJIIL = ((C417570GIu) event).LIZIZ;
        }
    }

    public final void LIZLLL(boolean z) {
        boolean z2;
        FragmentActivity fragmentActivity;
        AiPortraitUserModelStruct modelInfoImpl;
        Integer remainingCreateTimesImpl;
        AiPortraitModelListResponse aiPortraitModelListResponse;
        AiPortraitUserModelStruct modelInfoImpl2;
        Integer dailyRemainingCreateTimesImpl;
        AiPortraitModelListResponse aiPortraitModelListResponse2;
        AiPortraitModelListResponse aiPortraitModelListResponse3;
        AiPortraitModelStruct aiPortraitModelStructLJ;
        AiPortraitModelListResponse aiPortraitModelListResponse4 = this.LJIIL;
        boolean z3 = true;
        if (aiPortraitModelListResponse4 == null || C0GHO.LJ(aiPortraitModelListResponse4) == null || (((aiPortraitModelListResponse2 = this.LJIIL) != null && (aiPortraitModelStructLJ = C0GHO.LJ(aiPortraitModelListResponse2)) != null && aiPortraitModelStructLJ.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFailed.getValue()) || (aiPortraitModelListResponse3 = this.LJIIL) == null || aiPortraitModelListResponse3.getStatusCodeImpl() != 0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        AiPortraitModelListResponse aiPortraitModelListResponse5 = this.LJIIL;
        if (aiPortraitModelListResponse5 != null && (modelInfoImpl = aiPortraitModelListResponse5.getModelInfoImpl()) != null && (remainingCreateTimesImpl = modelInfoImpl.getRemainingCreateTimesImpl()) != null && remainingCreateTimesImpl.intValue() > 0 && (aiPortraitModelListResponse = this.LJIIL) != null && (modelInfoImpl2 = aiPortraitModelListResponse.getModelInfoImpl()) != null && (dailyRemainingCreateTimesImpl = modelInfoImpl2.getDailyRemainingCreateTimesImpl()) != null && dailyRemainingCreateTimesImpl.intValue() > 0) {
            z3 = false;
        }
        if ((!z || !z2 || !z3) && (fragmentActivity = this.LJIIJJI) != null) {
            fragmentActivity.finish();
        }
    }

    public final void LJIILJJIL(boolean z) {
        View view;
        View view2;
        if (z) {
            if (InspirationTabAllMaterialsSupportCollection.getEnable() && (view2 = this.LIZLLL) != null && view2.getVisibility() == 0) {
                ImageView imageView = this.LJI;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f082a6d);
                }
                ImageView imageView2 = this.LJI;
                if (imageView2 != null) {
                    imageView2.setTag(Boolean.TRUE);
                    return;
                }
                return;
            }
            ImageView imageView3 = this.LJII;
            if (imageView3 != null) {
                imageView3.setImageResource(R.drawable.__res_0x7f082a6d);
            }
            DuxTextView duxTextView = this.LJIIIZ;
            if (duxTextView != null) {
                duxTextView.setText(R.string.__res_0x7f117405);
            }
            DuxTextView duxTextView2 = this.LJIIIZ;
            if (duxTextView2 == null) {
                return;
            }
            duxTextView2.setTag(Boolean.TRUE);
            return;
        }
        if (InspirationTabAllMaterialsSupportCollection.getEnable() && (view = this.LIZLLL) != null && view.getVisibility() == 0) {
            ImageView imageView4 = this.LJI;
            if (imageView4 != null) {
                imageView4.setImageResource(R.drawable.__res_0x7f082a6c);
            }
            ImageView imageView5 = this.LJI;
            if (imageView5 == null) {
                return;
            }
            imageView5.setTag(Boolean.FALSE);
            return;
        }
        ImageView imageView6 = this.LJII;
        if (imageView6 != null) {
            imageView6.setImageResource(R.drawable.__res_0x7f082a6c);
        }
        DuxTextView duxTextView3 = this.LJIIIZ;
        if (duxTextView3 != null) {
            duxTextView3.setText(R.string.__res_0x7f117404);
        }
        DuxTextView duxTextView4 = this.LJIIIZ;
        if (duxTextView4 == null) {
            return;
        }
        duxTextView4.setTag(Boolean.FALSE);
    }

    public static boolean LJ(TmpMaterialDetail tmpMaterialDetail) {
        String str;
        TemplateResponseItem template;
        Long lValueOf;
        int type = tmpMaterialDetail.getType();
        if (type != InspirationMaterialType.Effect.getType() && type != InspirationMaterialType.AigcEffect.getType()) {
            if ((type == InspirationMaterialType.VideoTemplateXingTu.getType() || type == InspirationMaterialType.VideoTemplateVimo.getType() || type == InspirationMaterialType.VideoTemplatePixel.getType() || type == InspirationMaterialType.UlikeTemplate.getType() || type == InspirationMaterialType.UlikeVimoTemplate.getType() || type == InspirationMaterialType.ImageTemplate.getType()) && (template = tmpMaterialDetail.getTemplate()) != null && (lValueOf = Long.valueOf(template.getId())) != null) {
                if (C2268221DjV.LIZ().LJJJJLI().LJJJIL(lValueOf.longValue()) == null) {
                    TemplateResponseItem template2 = tmpMaterialDetail.getTemplate();
                    if (template2 != null && template2.isCollected()) {
                        return true;
                    }
                    return false;
                }
                return Intrinsics.areEqual(C2268221DjV.LIZ().LJJJJLI().LJJJIL(lValueOf.longValue()), Boolean.TRUE);
            }
            return false;
        }
        NewFaceStickerBean effect = tmpMaterialDetail.getEffect();
        if (effect != null && (str = effect.id) != null) {
            if (C2268221DjV.LIZ().LJJJJLI().LJJIL(str) == null) {
                NewFaceStickerBean effect2 = tmpMaterialDetail.getEffect();
                if (effect2 != null && effect2.isFavorite) {
                    return true;
                }
                return false;
            }
            return Intrinsics.areEqual(C2268221DjV.LIZ().LJJJJLI().LJJIL(str), Boolean.TRUE);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail r23, com.ss.android.ugc.aweme.rv.ICategory r24, int r25) {
        /*
            Method dump skipped, instructions count: 545
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic.LIZJ(com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail, com.ss.android.ugc.aweme.rv.ICategory, int):void");
    }

    public final void LJII(boolean z, TmpMaterialDetail tmpMaterialDetail, Aweme aweme, ICategory iCategory) {
        String str;
        String str2;
        String str3;
        int type = tmpMaterialDetail.getType();
        if (type != InspirationMaterialType.Effect.getType() && type != InspirationMaterialType.AigcEffect.getType()) {
            if (type != InspirationMaterialType.VideoTemplateXingTu.getType() && type != InspirationMaterialType.VideoTemplateVimo.getType() && type != InspirationMaterialType.VideoTemplatePixel.getType() && type != InspirationMaterialType.UlikeTemplate.getType() && type != InspirationMaterialType.UlikeVimoTemplate.getType()) {
                if (type == InspirationMaterialType.ImageTemplate.getType()) {
                    if (z) {
                        str3 = "favourite_template";
                    } else {
                        str3 = "cancel_favourite_template";
                    }
                    CreativeMonitorExperiment.LJII(str3, new ALambdaS232S0300000_9(tmpMaterialDetail, aweme, iCategory, 5));
                    return;
                }
                return;
            }
            if (z) {
                str2 = "favourite_mv";
            } else {
                str2 = "cancel_favourite_mv";
            }
            CreativeMonitorExperiment.LJII(str2, new ALambdaS89S0400000_9(tmpMaterialDetail, this, aweme, iCategory, 5));
            return;
        }
        if (z) {
            str = "favourite_prop";
        } else {
            str = "cancel_favourite_prop";
        }
        CreativeMonitorExperiment.LJII(str, new ALambdaS232S0300000_9(tmpMaterialDetail, aweme, iCategory, 4));
    }

    public final void LJIILIIL(TmpMaterialDetail tmpMaterialDetail, Aweme aweme, boolean z, ICategory iCategory, int i) {
        NewFaceStickerBean effect;
        String str;
        boolean z2;
        boolean z3;
        if (tmpMaterialDetail != null && (effect = tmpMaterialDetail.getEffect()) != null && (str = effect.id) != null) {
            if (!z) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                LJIILJJIL(z2);
                C0G9Z c0g9zLJJIJIIJIL = C2268221DjV.LIZ().LJJIJIIJIL();
                C0GU1 c0gu1 = (C0GU1) this.LJIILLIIL.getValue();
                List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
                if (!z) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c0g9zLJJIJIIJIL.collectEffect(c0gu1, "default", listListOf, z3, new ALambdaS0S1410000_9(str, z, this, tmpMaterialDetail, aweme, iCategory, 0), new ALambdaS80S0110000_9(this, z, 9));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ins1.de.rec101", "toggleEffectCollect", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LJIIIIZZ(this, iCategory, i, tmpMaterialDetail, "favorite_icon");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(final com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic r10, final com.ss.android.ugc.aweme.rv.ICategory r11, final int r12, final com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail r13, final java.lang.String r14) {
        /*
            r9 = 0
            r8 = r10
            r8.getClass()
            com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic$mobUserClick$1 r3 = new com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic$mobUserClick$1
            r7 = r14
            r6 = r13
            r5 = r12
            r4 = r11
            r3.<init>()
            java.lang.String r0 = "click_inspiration_card_icon"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r3)
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.inspire.model.InspireCategory
            r3 = 0
            if (r0 == 0) goto Le4
            r2 = r4
            com.ss.android.ugc.aweme.inspire.model.InspireCategory r2 = (com.ss.android.ugc.aweme.inspire.model.InspireCategory) r2
            if (r2 == 0) goto Le5
            int r0 = r2.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L25:
            X.0Gdl r0 = com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings.LIZ()
            if (r0 == 0) goto Le1
            int r0 = r0.LIZJ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L33:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L94
            if (r2 == 0) goto Lde
            int r0 = r2.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L43:
            X.0Gdl r0 = com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings.LIZ()
            if (r0 == 0) goto Ldb
            int r0 = r0.LIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L51:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L94
            if (r2 == 0) goto Ld9
            int r0 = r2.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L61:
            X.0Gdl r0 = com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings.LIZ()
            if (r0 == 0) goto L6f
            int r0 = r0.LJIIIIZZ()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
        L6f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r9)
            if (r0 != 0) goto L94
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.inspire.ab.RecordInspireAIGCTestCategoryIds.LIZIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            if (r1 == 0) goto L95
            if (r2 == 0) goto L89
            int r0 = r2.getId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L89:
            java.lang.String r0 = java.lang.String.valueOf(r3)
            boolean r1 = kotlin.collections.ArraysKt.contains(r1, r0)
            r0 = 1
            if (r1 != r0) goto L95
        L94:
            return
        L95:
            int r1 = r6.getType()
            com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType r0 = com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType.VideoTemplateVimo
            int r0 = r0.getType()
            if (r1 == r0) goto Lc9
            com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType r0 = com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType.VideoTemplatePixel
            int r0 = r0.getType()
            if (r1 == r0) goto Lc9
            com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType r0 = com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType.ImageTemplate
            int r0 = r0.getType()
            if (r1 == r0) goto Lc9
            com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType r0 = com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType.VideoTemplateXingTu
            int r0 = r0.getType()
            if (r1 == r0) goto Lc9
            com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType r0 = com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType.UlikeTemplate
            int r0 = r0.getType()
            if (r1 == r0) goto Lc9
            com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType r0 = com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType.UlikeVimoTemplate
            int r0 = r0.getType()
            if (r1 != r0) goto L94
        Lc9:
            kotlin.jvm.internal.ALambdaS33S0301000_9 r9 = new kotlin.jvm.internal.ALambdaS33S0301000_9
            r14 = 1
            r10 = r4
            r11 = r6
            r12 = r8
            r13 = r5
            r9.<init>(r10, r11, r12, r13, r14)
            java.lang.String r0 = "select_mv"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r9)
            return
        Ld9:
            r1 = r9
            goto L61
        Ldb:
            r0 = r9
            goto L51
        Lde:
            r1 = r9
            goto L43
        Le1:
            r0 = r9
            goto L33
        Le4:
            r2 = r9
        Le5:
            r1 = r9
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic.LJIIIIZZ(com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic, com.ss.android.ugc.aweme.rv.ICategory, int, com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0055 A[PHI: r14
      0x0055: PHI (r14v3 java.lang.String) = (r14v1 java.lang.String), (r14v4 java.lang.String) binds: [B:22:0x0053, B:20:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ad A[PHI: r13
      0x00ad: PHI (r13v5 java.lang.String) = (r13v3 java.lang.String), (r13v6 java.lang.String) binds: [B:41:0x00ab, B:39:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail r23, com.ss.android.ugc.aweme.rv.ICategory r24, com.ss.android.ugc.aweme.feed.model.Aweme r25, int r26, com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedMobParam r27) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic.LIZ(com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail, com.ss.android.ugc.aweme.rv.ICategory, com.ss.android.ugc.aweme.feed.model.Aweme, int, com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedMobParam):void");
    }

    public static final boolean LIZIZ(NewFaceStickerBean newFaceStickerBean, ICategory iCategory, TmpMaterialDetail tmpMaterialDetail, FragmentActivity fragmentActivity, RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic, String str, Effect effect) {
        if (!C424330Gdg.LJI(effect)) {
            IRecordInspireDetailService iRecordInspireDetailServiceLJJJJLI = C2268221DjV.LIZ().LJJJJLI();
            String logid = tmpMaterialDetail.getLogid();
            recordInspireBottomPresenterLogic.getClass();
            return iRecordInspireDetailServiceLJJJJLI.LJJIZ(newFaceStickerBean, iCategory, logid, fragmentActivity, LJFF("card_detail_page"), "main", recordInspireBottomPresenterLogic.LJIILJJIL);
        }
        IRecordInspireDetailService iRecordInspireDetailServiceLJJJJLI2 = C2268221DjV.LIZ().LJJJJLI();
        String logid2 = tmpMaterialDetail.getLogid();
        recordInspireBottomPresenterLogic.getClass();
        return iRecordInspireDetailServiceLJJJJLI2.LJJJJI(str, iCategory, logid2, fragmentActivity, LJFF("card_detail_page"), "main", recordInspireBottomPresenterLogic.LJIILJJIL);
    }

    public static void LJIIIZ(RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic, boolean z, String str, int i, boolean z2, Integer num, String str2, int i2) {
        String str3 = str2;
        Integer num2 = num;
        if ((i2 & 16) != 0) {
            num2 = 0;
        }
        String str4 = "";
        if ((i2 & 32) != 0) {
            str3 = "";
        }
        if ((i2 & 64) == 0) {
            str4 = null;
        }
        recordInspireBottomPresenterLogic.getClass();
        CreativeMonitorExperiment.LJII("mv_template_collection_error_state", new RecordInspireBottomPresenterLogic$monitorCollect$1(z, num2, str3, str4, str, i, z2));
    }
}
