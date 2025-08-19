package kotlin.jvm.internal;

import X.C0TEI;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.coverchoose.CoverEventInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NewCoverLayerMobParams;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creative.NewCoverMobParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class ALambdaS2S1311000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS2S1311000_18 r7, java.lang.Object r8) {
        /*
            X.0JhM r8 = (X.C503050JhM) r8
            java.lang.Object r2 = r7.l3
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow r2 = (com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow) r2
            r0 = 0
            r2.D = r0
            java.lang.Object r1 = r7.l2
            X.0SwN r1 = (X.InterfaceC741680SwN) r1
            X.0SwN r0 = r2.j
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L21
            java.lang.Object r0 = r7.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L1e
            r0.invoke()
        L1e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L21:
            android.graphics.Bitmap r0 = r8.LIZ
            boolean r0 = r0.isRecycled()
            if (r0 == 0) goto L57
            java.lang.Object r2 = r7.l3
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow r2 = (com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow) r2
            boolean r0 = r2.h
            if (r0 != 0) goto L57
            boolean r0 = r2.i
            if (r0 != 0) goto L57
            java.lang.Object r3 = r7.l2
            X.0SwN r3 = (X.InterfaceC741680SwN) r3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "retry_"
            r1.append(r0)
            java.lang.String r0 = r7.s0
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r5 = r7.z4
            java.lang.Object r6 = r7.l1
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            int r7 = r7.i5
            r2.LJIILJJIL(r3, r4, r5, r6, r7)
            goto L1e
        L57:
            java.lang.Object r3 = r7.l3
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow r3 = (com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow) r3
            java.lang.Object r2 = r7.l2
            X.0SwN r2 = (X.InterfaceC741680SwN) r2
            android.graphics.Bitmap r1 = r8.LIZ
            java.lang.Object r0 = r7.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r3.LJIILIIL(r2, r1, r0)
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S1311000_18.invoke$1(kotlin.jvm.internal.ALambdaS2S1311000_18, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS2S1311000_18 r7, java.lang.Object r8) {
        /*
            X.0JhM r8 = (X.C503050JhM) r8
            java.lang.Object r2 = r7.l3
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow r2 = (com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow) r2
            r0 = 0
            r2.D = r0
            java.lang.Object r1 = r7.l2
            X.0SwN r1 = (X.InterfaceC741680SwN) r1
            X.0SwN r0 = r2.j
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L21
            java.lang.Object r0 = r7.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L1e
            r0.invoke()
        L1e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L21:
            android.graphics.Bitmap r0 = r8.LIZ
            boolean r0 = r0.isRecycled()
            if (r0 == 0) goto L57
            java.lang.Object r2 = r7.l3
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow r2 = (com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow) r2
            boolean r0 = r2.h
            if (r0 != 0) goto L57
            boolean r0 = r2.i
            if (r0 != 0) goto L57
            java.lang.Object r3 = r7.l2
            X.0SwN r3 = (X.InterfaceC741680SwN) r3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "retry_"
            r1.append(r0)
            java.lang.String r0 = r7.s0
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r5 = r7.z4
            java.lang.Object r6 = r7.l1
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            int r7 = r7.i5
            r2.LJIILJJIL(r3, r4, r5, r6, r7)
            goto L1e
        L57:
            java.lang.Object r3 = r7.l3
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow r3 = (com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow) r3
            java.lang.Object r2 = r7.l2
            X.0SwN r2 = (X.InterfaceC741680SwN) r2
            android.graphics.Bitmap r1 = r8.LIZ
            java.lang.Object r0 = r7.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r3.LJIILIIL(r2, r1, r0)
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S1311000_18.invoke$2(kotlin.jvm.internal.ALambdaS2S1311000_18, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1311000_18 aLambdaS2S1311000_18, Object obj) {
        List<String> fontID;
        List<String> fontName;
        List<String> textColor;
        List<String> coverTitleID;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Integer numValueOf;
        Integer numValueOf2;
        Float fValueOf;
        Boolean boolValueOf5;
        NewCoverLayerMobParams newCoverLayerMobParams;
        NewCoverLayerMobParams newCoverLayerMobParams2;
        boolean z;
        String videoCoverSource;
        Boolean boolValueOf6;
        Boolean boolValueOf7;
        Boolean boolValueOf8;
        Integer numValueOf3;
        List<String> textContent;
        int iIntValue;
        NleCoverEditDraftModel nleCoverEditDraftModel;
        NewCoverMobParams newCoverMobParams;
        Integer numIsRecommendText;
        int iIntValue2;
        NleCoverEditDraftModel nleCoverEditDraftModel2;
        NewCoverMobParams newCoverMobParams2;
        Integer numIsDragCover;
        String itemId;
        String str;
        List<String> textTemplateID;
        String coverToolsInfo;
        PublishModel publishModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ((NewCoverMob) aLambdaS2S1311000_18.l3).LIZIZ();
        NewCoverLayerMobParams newCoverLayerMobParams3 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        String strOptString = null;
        if (newCoverLayerMobParams3 != null) {
            fontID = newCoverLayerMobParams3.getFontID();
        } else {
            fontID = null;
        }
        eventMapBuilderLIZIZ.appendParam("font_id", C0TEI.LIZ(fontID));
        NewCoverLayerMobParams newCoverLayerMobParams4 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams4 != null) {
            fontName = newCoverLayerMobParams4.getFontName();
        } else {
            fontName = null;
        }
        eventMapBuilderLIZIZ.appendParam("font_name", C0TEI.LIZ(fontName));
        NewCoverLayerMobParams newCoverLayerMobParams5 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams5 != null) {
            textColor = newCoverLayerMobParams5.getTextColor();
        } else {
            textColor = null;
        }
        eventMapBuilderLIZIZ.appendParam("text_color", C0TEI.LIZ(textColor));
        AutoCutManager autoCutManager = AutoCutManager.LIZ;
        eventMapBuilderLIZIZ.appendParam("is_use_ai_cover_selection", C0TEI.LIZIZ(Boolean.valueOf(AutoCutManager.LIZLLL)));
        NewCoverLayerMobParams newCoverLayerMobParams6 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams6 != null) {
            coverTitleID = newCoverLayerMobParams6.getCoverTitleID();
        } else {
            coverTitleID = null;
        }
        eventMapBuilderLIZIZ.appendParam("cover_title_id", C0TEI.LIZ(coverTitleID));
        NewCoverLayerMobParams newCoverLayerMobParams7 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams7 != null) {
            boolValueOf = Boolean.valueOf(newCoverLayerMobParams7.isRecTitleBefore());
        } else {
            boolValueOf = null;
        }
        eventMapBuilderLIZIZ.appendParam("is_rec_title_before", C0TEI.LIZIZ(boolValueOf));
        NewCoverLayerMobParams newCoverLayerMobParams8 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams8 != null) {
            boolValueOf2 = Boolean.valueOf(newCoverLayerMobParams8.isPicAdjust());
        } else {
            boolValueOf2 = null;
        }
        eventMapBuilderLIZIZ.appendParam("is_pic_adjust", C0TEI.LIZIZ(boolValueOf2));
        NewCoverLayerMobParams newCoverLayerMobParams9 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams9 != null) {
            boolValueOf3 = Boolean.valueOf(newCoverLayerMobParams9.isSticker());
        } else {
            boolValueOf3 = null;
        }
        eventMapBuilderLIZIZ.appendParam("is_sticker", C0TEI.LIZIZ(boolValueOf3));
        NewCoverLayerMobParams newCoverLayerMobParams10 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams10 != null) {
            boolValueOf4 = Boolean.valueOf(newCoverLayerMobParams10.isPicUpload());
        } else {
            boolValueOf4 = null;
        }
        eventMapBuilderLIZIZ.appendParam("is_pic_upload", C0TEI.LIZIZ(boolValueOf4));
        NewCoverLayerMobParams newCoverLayerMobParams11 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams11 != null) {
            numValueOf = Integer.valueOf(newCoverLayerMobParams11.getCoverWidth());
        } else {
            numValueOf = null;
        }
        eventMapBuilderLIZIZ.appendParam("cover_width", numValueOf);
        NewCoverLayerMobParams newCoverLayerMobParams12 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams12 != null) {
            numValueOf2 = Integer.valueOf(newCoverLayerMobParams12.getCoverHeight());
        } else {
            numValueOf2 = null;
        }
        eventMapBuilderLIZIZ.appendParam("cover_height", numValueOf2);
        NewCoverLayerMobParams newCoverLayerMobParams13 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams13 != null) {
            fValueOf = Float.valueOf(newCoverLayerMobParams13.getCoverWhratio());
        } else {
            fValueOf = null;
        }
        eventMapBuilderLIZIZ.appendParam("cover_whratio", fValueOf);
        eventMapBuilderLIZIZ.appendParam("is_cover_adjust", aLambdaS2S1311000_18.z4 ? 1 : 0);
        NewCoverLayerMobParams newCoverLayerMobParams14 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams14 != null) {
            boolValueOf5 = Boolean.valueOf(newCoverLayerMobParams14.isRecommendPic());
        } else {
            boolValueOf5 = null;
        }
        eventMapBuilderLIZIZ.appendParam("is_recommend_pic", C0TEI.LIZIZ(boolValueOf5));
        NewCoverLayerMobParams newCoverLayerMobParams15 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if ((newCoverLayerMobParams15 != null && newCoverLayerMobParams15.isCoverTemplate()) || (((newCoverLayerMobParams = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2) != null && newCoverLayerMobParams.isText()) || ((newCoverLayerMobParams2 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2) != null && newCoverLayerMobParams2.isTextTemplate()))) {
            z = true;
        } else {
            z = false;
        }
        eventMapBuilderLIZIZ.appendParam("is_use_cover_edit_except_pic_adjust", C0TEI.LIZIZ(Boolean.valueOf(z)));
        NewCoverLayerMobParams newCoverLayerMobParams16 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams16 != null && (videoCoverSource = newCoverLayerMobParams16.getVideoCoverSource()) != null) {
            if (videoCoverSource.length() == 0) {
                videoCoverSource = "pic_adjust";
            }
        } else {
            videoCoverSource = null;
        }
        eventMapBuilderLIZIZ.appendParam("video_cover_source", videoCoverSource);
        NewCoverLayerMobParams newCoverLayerMobParams17 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams17 != null) {
            boolValueOf6 = Boolean.valueOf(newCoverLayerMobParams17.isCoverTemplate());
        } else {
            boolValueOf6 = null;
        }
        eventMapBuilderLIZIZ.appendParam("is_cover_template", C0TEI.LIZIZ(boolValueOf6));
        NewCoverLayerMobParams newCoverLayerMobParams18 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams18 != null) {
            boolValueOf7 = Boolean.valueOf(newCoverLayerMobParams18.isTextTemplate());
        } else {
            boolValueOf7 = null;
        }
        eventMapBuilderLIZIZ.appendParam("is_text_template", C0TEI.LIZIZ(boolValueOf7));
        NewCoverLayerMobParams newCoverLayerMobParams19 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams19 != null) {
            boolValueOf8 = Boolean.valueOf(newCoverLayerMobParams19.isNewText());
        } else {
            boolValueOf8 = null;
        }
        eventMapBuilderLIZIZ.appendParam("is_text", C0TEI.LIZIZ(boolValueOf8));
        NewCoverLayerMobParams newCoverLayerMobParams20 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams20 != null) {
            numValueOf3 = Integer.valueOf(newCoverLayerMobParams20.getTextNum());
        } else {
            numValueOf3 = null;
        }
        eventMapBuilderLIZIZ.appendParam("text_num", numValueOf3);
        NewCoverLayerMobParams newCoverLayerMobParams21 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams21 != null) {
            textContent = newCoverLayerMobParams21.getTextContent();
        } else {
            textContent = null;
        }
        eventMapBuilderLIZIZ.appendParam("text_content", C0TEI.LIZ(textContent));
        NewCoverMob newCoverMob = (NewCoverMob) aLambdaS2S1311000_18.l3;
        NewCoverLayerMobParams newCoverLayerMobParams22 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams22 != null && (iIntValue = newCoverLayerMobParams22.isRecommendText()) == 1) {
            newCoverMob.getClass();
        } else {
            ICoverEditData iCoverEditData = newCoverMob.LIZ;
            if (iCoverEditData != null && (nleCoverEditDraftModel = iCoverEditData.getNleCoverEditDraftModel()) != null && (newCoverMobParams = nleCoverEditDraftModel.getNewCoverMobParams()) != null && (numIsRecommendText = newCoverMobParams.isRecommendText()) != null) {
                iIntValue = numIsRecommendText.intValue();
            } else {
                iIntValue = 0;
            }
        }
        eventMapBuilderLIZIZ.appendParam("is_recommend_text", iIntValue);
        NewCoverMob newCoverMob2 = (NewCoverMob) aLambdaS2S1311000_18.l3;
        NewCoverLayerMobParams newCoverLayerMobParams23 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams23 != null && (iIntValue2 = newCoverLayerMobParams23.isDragCover()) == 1) {
            newCoverMob2.getClass();
        } else {
            ICoverEditData iCoverEditData2 = newCoverMob2.LIZ;
            if (iCoverEditData2 != null && (nleCoverEditDraftModel2 = iCoverEditData2.getNleCoverEditDraftModel()) != null && (newCoverMobParams2 = nleCoverEditDraftModel2.getNewCoverMobParams()) != null && (numIsDragCover = newCoverMobParams2.isDragCover()) != null) {
                iIntValue2 = numIsDragCover.intValue();
            } else {
                iIntValue2 = 0;
            }
        }
        eventMapBuilderLIZIZ.appendParam("is_drag_cover", iIntValue2);
        NewCoverLayerMobParams newCoverLayerMobParams24 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams24 != null) {
            itemId = newCoverLayerMobParams24.getItemId();
        } else {
            itemId = null;
        }
        eventMapBuilderLIZIZ.appendParam("item_id", itemId);
        eventMapBuilderLIZIZ.appendParam("is_from_after_pub_detect", aLambdaS2S1311000_18.i5);
        eventMapBuilderLIZIZ.appendParam("enter_from", aLambdaS2S1311000_18.s0);
        NewCoverLayerMobParams newCoverLayerMobParams25 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams25 != null && newCoverLayerMobParams25.isCoverTemplate()) {
            eventMapBuilderLIZIZ.appendParam("cover_template_id", ((NewCoverLayerMobParams) aLambdaS2S1311000_18.l2).getCoverTemplateID());
            NewCoverMob newCoverMob3 = (NewCoverMob) aLambdaS2S1311000_18.l3;
            if (StringExtKt.isNotNullOrEmpty(newCoverMob3.LIZLLL)) {
                strOptString = newCoverMob3.LIZLLL;
            } else {
                ICoverEditData iCoverEditData3 = newCoverMob3.LIZ;
                if (iCoverEditData3 != null && (publishModel = iCoverEditData3.getPublishModel()) != null) {
                    coverToolsInfo = publishModel.getCoverToolsInfo();
                } else {
                    coverToolsInfo = null;
                }
                if (StringExtKt.isNotNullOrEmpty(coverToolsInfo)) {
                    Intrinsics.checkNotNull(coverToolsInfo);
                    strOptString = new JSONObject(coverToolsInfo).optString("cover_tab_name");
                }
            }
            eventMapBuilderLIZIZ.appendParam("cover_tab_name", strOptString);
        }
        NewCoverLayerMobParams newCoverLayerMobParams26 = (NewCoverLayerMobParams) aLambdaS2S1311000_18.l2;
        if (newCoverLayerMobParams26 != null && newCoverLayerMobParams26.isTextTemplate() && (textTemplateID = ((NewCoverLayerMobParams) aLambdaS2S1311000_18.l2).getTextTemplateID()) != null && (!textTemplateID.isEmpty())) {
            eventMapBuilderLIZIZ.appendParam("text_template_id", C0TEI.LIZ(((NewCoverLayerMobParams) aLambdaS2S1311000_18.l2).getTextTemplateID()));
            eventMapBuilderLIZIZ.appendParam("text_template_content", C0TEI.LIZ(((NewCoverLayerMobParams) aLambdaS2S1311000_18.l2).getTextTemplateContent()));
        }
        if (AutoCutManager.LIZLLL) {
            if (AutoCutManager.LJ) {
                str = "active";
            } else {
                str = "passive";
            }
            eventMapBuilderLIZIZ.appendParam("ai_cover_selection_type", str);
        }
        CoverEventInfo coverEventInfo = (CoverEventInfo) aLambdaS2S1311000_18.l1;
        if (coverEventInfo != null) {
            eventMapBuilderLIZIZ.appendParam("detect_result", coverEventInfo.getDetectResult());
            eventMapBuilderLIZIZ.appendParam("low_quality_num", coverEventInfo.getLowQualityNum());
            eventMapBuilderLIZIZ.appendParam("low_quality_detail", coverEventInfo.getLowQualityDetail());
        }
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1311000_18(NewCoverMob newCoverMob, NewCoverLayerMobParams newCoverLayerMobParams, boolean z, int i, String str, CoverEventInfo coverEventInfo, int i2) {
        super(1);
        this.$t = i2;
        this.l3 = newCoverMob;
        this.l2 = newCoverLayerMobParams;
        this.z4 = z;
        this.i5 = i;
        this.s0 = str;
        this.l1 = coverEventInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S1311000_18(InfiniWindow infiniWindow, InfiniWindow infiniWindow2, InterfaceC741680SwN interfaceC741680SwN, Function0<Unit> function0, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l3 = infiniWindow;
        this.l2 = infiniWindow2;
        this.l1 = interfaceC741680SwN;
        this.s0 = function0;
        this.z4 = str;
        this.i5 = z ? 1 : 0;
    }
}
