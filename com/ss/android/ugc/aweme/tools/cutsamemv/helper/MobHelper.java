package com.ss.android.ugc.aweme.tools.cutsamemv.helper;

import X.C424420Gdp;
import X.C425330GfI;
import X.C432630Gr4;
import X.C432830GrO;
import X.C432840GrP;
import X.C765500Tth;
import X.InterfaceC432780GrJ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.Category;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S10100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS8S3100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static EventMapBuilder LIZ() {
        String shootWay;
        String str;
        ShortVideoContext shortVideoContext;
        ShortVideoContext shortVideoContext2;
        EditReportModel editReportModel;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        WeakReference<ShortVideoContext> weakReference = C432830GrO.LJ;
        Long lValueOf = null;
        if (weakReference != null && (shortVideoContext2 = weakReference.get()) != null && (editReportModel = shortVideoContext2.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
        WeakReference<ShortVideoContext> weakReference2 = C432830GrO.LJ;
        if (weakReference2 != null && (shortVideoContext = weakReference2.get()) != null) {
            str = shortVideoContext.F;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("creation_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", "mv_preview");
        eventMapBuilderNewBuilder.appendParam("content_type", "jianying_mv");
        eventMapBuilderNewBuilder.appendParam("content_source", "upload");
        NewMvItem newMvItemLIZ = C432830GrO.LIZ();
        if (newMvItemLIZ != null) {
            lValueOf = Long.valueOf(newMvItemLIZ.getId());
        }
        eventMapBuilderNewBuilder.appendParam("mv_id", lValueOf);
        return eventMapBuilderNewBuilder;
    }

    public static String LJII(String str) {
        if (Intrinsics.areEqual(str, "收藏")) {
            return "favourite";
        }
        if (Intrinsics.areEqual(str, "热门")) {
            return "hot";
        }
        if (str != null) {
            return str;
        }
        return "";
    }

    public static void LIZJ(NewMvItem newMvItem, String str, String str2, String str3) {
        CreativeMonitorExperiment.LJII("click_upload_tab", new ALambdaS8S3100000_9(str, str2, str3, newMvItem, 5));
    }

    public static void LIZIZ(NewMvItem newMvItem, String str, String str2, Boolean bool) {
        String string;
        User author;
        String uid;
        Music music;
        String string2;
        Object obj;
        String str3;
        String str4;
        Object obj2;
        Music music2;
        String str5 = str;
        Object obj3 = "0";
        if (newMvItem == null) {
            return;
        }
        String str6 = "";
        if (newMvItem.isJianying()) {
            InterfaceC432780GrJ interfaceC432780GrJ = C432630Gr4.LIZIZ;
            if (interfaceC432780GrJ != null) {
                Pair[] pairArr = new Pair[9];
                CutsameDataItem cutsameDataItem = newMvItem.getCutsameDataItem();
                if (cutsameDataItem == null || (music2 = cutsameDataItem.getMusic()) == null || (string2 = Long.valueOf(music2.getId()).toString()) == null) {
                    string2 = "";
                }
                pairArr[0] = TuplesKt.to("music_id", string2);
                if (str5 == null) {
                    str5 = "";
                }
                pairArr[1] = TuplesKt.to("group_id", str5);
                String awemeAuthorId = newMvItem.getAwemeAuthorId();
                if (awemeAuthorId == null) {
                    awemeAuthorId = "";
                }
                pairArr[2] = TuplesKt.to("author_id", awemeAuthorId);
                pairArr[3] = TuplesKt.to("template_type", "jianying");
                pairArr[4] = TuplesKt.to("template_id", String.valueOf(newMvItem.getId()));
                try {
                    if (!FamiliarVideoCutServiceImpl.LJIJJ().LJIILJJIL(C765500Tth.LIZIZ())) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    Result.m1866constructorimpl(obj2);
                    obj = obj2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.cut.h.MobHelper", "mobClickSameTemplate", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                if (!Result.m1872isFailureimpl(obj)) {
                    obj3 = obj;
                }
                pairArr[5] = TuplesKt.to("is_videocut_ready", obj3);
                pairArr[6] = TuplesKt.to("jianying_mv_id", String.valueOf(newMvItem.getId()));
                if (!Intrinsics.areEqual(str2, "trends_page") && !Intrinsics.areEqual(str2, "trends_feed")) {
                    str3 = "music_detail";
                } else {
                    str3 = str2;
                }
                pairArr[7] = TuplesKt.to("enter_from", str3);
                if (str2 != null) {
                    str6 = str2;
                }
                pairArr[8] = TuplesKt.to("enter_method", str6);
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                if (bool != null) {
                    if (bool.booleanValue()) {
                        str4 = "same_template";
                    } else {
                        str4 = "download_videocut";
                    }
                    mapMutableMapOf.put("icon_type", str4);
                }
                interfaceC432780GrJ.LJFF("click_same_template", mapMutableMapOf, false);
                return;
            }
            return;
        }
        InterfaceC432780GrJ interfaceC432780GrJ2 = C432630Gr4.LIZIZ;
        if (interfaceC432780GrJ2 != null) {
            Pair[] pairArr2 = new Pair[5];
            CutsameDataItem cutsameDataItem2 = newMvItem.getCutsameDataItem();
            if (cutsameDataItem2 == null || (music = cutsameDataItem2.getMusic()) == null || (string = Long.valueOf(music.getId()).toString()) == null) {
                string = "";
            }
            pairArr2[0] = TuplesKt.to("music_id", string);
            if (str5 == null) {
                str5 = "";
            }
            pairArr2[1] = TuplesKt.to("group_id", str5);
            CutsameDataItem cutsameDataItem3 = newMvItem.getCutsameDataItem();
            if (cutsameDataItem3 != null && (author = cutsameDataItem3.getAuthor()) != null && (uid = author.getUid()) != null) {
                str6 = uid;
            }
            pairArr2[2] = TuplesKt.to("author_id", str6);
            pairArr2[3] = TuplesKt.to("template_type", "mv");
            pairArr2[4] = TuplesKt.to("mv_id", String.valueOf(newMvItem.getId()));
            interfaceC432780GrJ2.LJFF("click_same_template", MapsKt__MapsKt.mapOf(pairArr2), false);
        }
    }

    public static void LIZLLL(boolean z, NewMvItem template, String enterFrom, String fromGroupId) {
        String string;
        String uid;
        User author;
        Music music;
        String string2;
        String uid2;
        Object obj;
        Object obj2;
        User author2;
        Music music2;
        Object obj3 = "0";
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(fromGroupId, "fromGroupId");
        String str = "favourite_template";
        if (template.isJianying()) {
            InterfaceC432780GrJ interfaceC432780GrJ = C432630Gr4.LIZIZ;
            if (interfaceC432780GrJ != null) {
                if (!z) {
                    str = "cancel_favourite_template";
                }
                Pair[] pairArr = new Pair[7];
                CutsameDataItem cutsameDataItem = template.getCutsameDataItem();
                if (cutsameDataItem == null || (music2 = cutsameDataItem.getMusic()) == null || (string2 = Long.valueOf(music2.getId()).toString()) == null) {
                    string2 = "";
                }
                pairArr[0] = TuplesKt.to("music_id", string2);
                pairArr[1] = TuplesKt.to("group_id", fromGroupId);
                CutsameDataItem cutsameDataItem2 = template.getCutsameDataItem();
                if (cutsameDataItem2 == null || (author2 = cutsameDataItem2.getAuthor()) == null || (uid2 = author2.getUid()) == null) {
                    uid2 = "";
                }
                pairArr[2] = TuplesKt.to("author_id", uid2);
                pairArr[3] = TuplesKt.to("template_type", "jianying");
                pairArr[4] = TuplesKt.to("jianying_mv_id", String.valueOf(template.getId()));
                try {
                    if (!FamiliarVideoCutServiceImpl.LJIJJ().LJIILJJIL(C765500Tth.LIZIZ())) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    Result.m1866constructorimpl(obj2);
                    obj = obj2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.cut.h.MobHelper", "mobFavouriteTemplate", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                if (!Result.m1872isFailureimpl(obj)) {
                    obj3 = obj;
                }
                pairArr[5] = TuplesKt.to("is_videocut_ready", obj3);
                pairArr[6] = TuplesKt.to("enter_from", enterFrom);
                interfaceC432780GrJ.LJFF(str, MapsKt__MapsKt.mapOf(pairArr), false);
                return;
            }
            return;
        }
        InterfaceC432780GrJ interfaceC432780GrJ2 = C432630Gr4.LIZIZ;
        if (interfaceC432780GrJ2 != null) {
            if (!z) {
                str = "cancel_favourite_template";
            }
            Pair[] pairArr2 = new Pair[6];
            CutsameDataItem cutsameDataItem3 = template.getCutsameDataItem();
            if (cutsameDataItem3 == null || (music = cutsameDataItem3.getMusic()) == null || (string = Long.valueOf(music.getId()).toString()) == null) {
                string = "";
            }
            pairArr2[0] = TuplesKt.to("music_id", string);
            pairArr2[1] = TuplesKt.to("group_id", fromGroupId);
            CutsameDataItem cutsameDataItem4 = template.getCutsameDataItem();
            if (cutsameDataItem4 == null || (author = cutsameDataItem4.getAuthor()) == null || (uid = author.getUid()) == null) {
                uid = "";
            }
            pairArr2[2] = TuplesKt.to("author_id", uid);
            pairArr2[3] = TuplesKt.to("template_type", "mv");
            pairArr2[4] = TuplesKt.to("mv_id", String.valueOf(template.getId()));
            pairArr2[5] = TuplesKt.to("enter_from", enterFrom);
            interfaceC432780GrJ2.LJFF(str, MapsKt__MapsKt.mapOf(pairArr2), false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem r7, java.lang.String r8, java.lang.String r9, java.lang.Integer r10, com.ss.android.ugc.aweme.tools.cutsamemv.data.Category r11) {
        /*
            java.lang.String r0 = "template"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "mvEntrance"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r7.getType()
            r4 = 0
            if (r0 != 0) goto Lcf
            com.ss.android.ugc.aweme.tools.cutsamemv.model.OldMvDataItem r0 = r7.getOldMvDataItem()
            if (r0 == 0) goto Ldb
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto Ldb
            java.lang.String r3 = r0.getName()
        L21:
            r0 = 8
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            kotlin.Pair r5 = new kotlin.Pair
            long r0 = r7.getId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "mv_id"
            r5.<init>(r0, r1)
            r0 = 0
            r2[r0] = r5
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r5 = ""
            if (r3 != 0) goto L3e
            r3 = r5
        L3e:
            java.lang.String r0 = "mv_name"
            r1.<init>(r0, r3)
            r3 = 1
            r2[r3] = r1
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "mv_card"
            r6.<init>(r1, r0)
            r0 = 2
            r2[r0] = r6
            kotlin.Pair r6 = new kotlin.Pair
            int r0 = r7.getType()
            if (r0 != r3) goto Lcc
            java.lang.String r1 = "jianying_mv"
        L5c:
            java.lang.String r0 = "content_type"
            r6.<init>(r0, r1)
            r0 = 3
            r2[r0] = r6
            java.lang.String r1 = "mv_recommend"
            java.lang.String r0 = "1"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 4
            r2[r0] = r1
            java.lang.String r0 = "mv_entrance"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r8)
            r0 = 5
            r2[r0] = r1
            java.lang.String r1 = "mv_request_id"
            java.lang.String r0 = r7.getMvRequestId()
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 6
            r2[r0] = r1
            java.lang.String r0 = r7.getLokiId()
            if (r0 == 0) goto L8c
            r5 = r0
        L8c:
            java.lang.String r0 = "mv_loki_id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r5)
            r0 = 7
            r2[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r2)
            java.util.Map r2 = kotlin.collections.MapsKt.toMutableMap(r0)
            kotlin.jvm.internal.ALambdaS893S0100000_9 r1 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            r0 = 712(0x2c8, float:9.98E-43)
            r1.<init>(r2, r0)
            X.C432840GrP.LIZIZ(r9, r1)
            kotlin.jvm.internal.ALambdaS888S0100000_4 r1 = new kotlin.jvm.internal.ALambdaS888S0100000_4
            r0 = 748(0x2ec, float:1.048E-42)
            r1.<init>(r2, r0)
            r0 = -1
            X.C432840GrP.LIZ(r0, r10, r1)
            if (r11 == 0) goto Lb8
            java.lang.String r4 = r11.getName()
        Lb8:
            kotlin.jvm.internal.ALambdaS893S0100000_9 r1 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            r0 = 713(0x2c9, float:9.99E-43)
            r1.<init>(r2, r0)
            X.C432840GrP.LIZIZ(r4, r1)
            X.0GrJ r1 = X.C432630Gr4.LIZIZ
            if (r1 == 0) goto Lcb
            java.lang.String r0 = "select_mv"
            r1.LJFF(r0, r2, r3)
        Lcb:
            return
        Lcc:
            java.lang.String r1 = "mv"
            goto L5c
        Lcf:
            com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem r0 = r7.getCutsameDataItem()
            if (r0 == 0) goto Ldb
            java.lang.String r3 = r0.getTitle()
            goto L21
        Ldb:
            r3 = r4
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.cutsamemv.helper.MobHelper.LJIIIIZZ(com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem, java.lang.String, java.lang.String, java.lang.Integer, com.ss.android.ugc.aweme.tools.cutsamemv.data.Category):void");
    }

    public static void LJI(NewMvItem newMvItem, String requestId, int i, Category category, String str, String str2) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(newMvItem, "newMvItem");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Pair[] pairArr = new Pair[8];
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        pairArr[0] = new Pair("enter_from", str2);
        pairArr[1] = new Pair("content_type", newMvItem.getContentType());
        pairArr[2] = TuplesKt.to("mv_recommend", ProfileManager.VERSION);
        pairArr[3] = TuplesKt.to("mv_location", String.valueOf(i + 1));
        String name = null;
        if (Intrinsics.areEqual(str, "album_page")) {
            if (category != null) {
                name = category.getName();
            }
            strValueOf = LJII(name);
        } else {
            if (category != null) {
                name = category.getName();
            }
            strValueOf = String.valueOf(name);
        }
        pairArr[4] = TuplesKt.to("mv_tab", strValueOf);
        pairArr[5] = TuplesKt.to("mv_request_id", requestId);
        pairArr[6] = TuplesKt.to("mv_type", newMvItem.mvTypeStr());
        String lokiId = newMvItem.getLokiId();
        if (lokiId != null) {
            str3 = lokiId;
        }
        pairArr[7] = TuplesKt.to("mv_loki_id", str3);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C432840GrP.LIZIZ(str, new ALambdaS893S0100000_9(mapMutableMapOf, (Map<String, String>) 711));
        if (newMvItem.isJianying()) {
            mapMutableMapOf.put("jianying_mv_id", String.valueOf(newMvItem.getId()));
        } else {
            mapMutableMapOf.put("mv_id", String.valueOf(newMvItem.getId()));
        }
        InterfaceC432780GrJ interfaceC432780GrJ = C432630Gr4.LIZIZ;
        if (interfaceC432780GrJ != null) {
            interfaceC432780GrJ.LJFF("mv_play", mapMutableMapOf, true);
        }
    }

    public static void LJFF(final int i, final String str, String str2, final String str3, final String str4, final String str5, final String str6, final String str7) {
        final String str8 = str2;
        CreativeMonitorExperiment.LJII("click_inspiration_card_icon", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.cutsamemv.helper.MobHelper$mobTemplateShootClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", C424420Gdp.LIZ.LIZIZ);
                creativeMobEvent.appendParam("shoot_way", C424420Gdp.LIZ.LIZ);
                creativeMobEvent.appendParam("shoot_enter_from", C424420Gdp.LIZ.LIZJ);
                creativeMobEvent.appendParamIfNotNull("tab_name", str);
                creativeMobEvent.appendParam("impr_position", i);
                creativeMobEvent.appendParam("card_type", str3);
                creativeMobEvent.appendParamIfNotNull("material_id", str8);
                creativeMobEvent.appendParam("enter_from", "card_detail_page");
                creativeMobEvent.appendParam("click_position", "shoot_icon");
                creativeMobEvent.appendParam("mv_type", str4);
                creativeMobEvent.appendParamIfNotNull("req_id", str5);
                creativeMobEvent.appendParamIfNotEmpty("mv_ability", str6);
                creativeMobEvent.appendParamIfNotEmpty("mv_provider", str7);
                return Unit.INSTANCE;
            }
        });
        if (str8 == null) {
            str8 = "";
        }
        C425330GfI.LIZJ(str8, "", null);
    }

    public static void LJ(NewMvItem newMvItem, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i) {
        String str10 = str9;
        String str11 = str8;
        String str12 = str7;
        String str13 = str6;
        String str14 = str5;
        String str15 = str4;
        if ((i & 16) != 0) {
            str15 = null;
        }
        if ((i & 32) != 0) {
            str14 = null;
        }
        if ((i & 64) != 0) {
            str13 = null;
        }
        if ((i & 128) != 0) {
            str12 = null;
        }
        if ((i & 256) != 0) {
            str11 = null;
        }
        if ((i & 512) != 0) {
            str10 = null;
        }
        CreativeMonitorExperiment.LJII("shoot", new ALambdaS0S10100000_9(str, str2, str3, newMvItem, str15, str14, str13, str12, str11, str10, (String) null, 0));
    }
}
