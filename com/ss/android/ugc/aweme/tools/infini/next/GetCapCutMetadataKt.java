package com.ss.android.ugc.aweme.tools.infini.next;

import X.C0TXK;
import X.C2268221DjV;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.util.UriUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.ThirdMetaData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.commerce.Anchor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS122S0101000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class GetCapCutMetadataKt {
    public static final UrlModel LJI(int i) {
        String string = UriUtil.getUriForResourceId(i).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        UrlModel urlModel = new UrlModel();
        ArrayList arrayList = new ArrayList();
        arrayList.add(string);
        urlModel.setUrlList(arrayList);
        return urlModel;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final String LIZJ(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1731750228:
                    if (str.equals("single_song")) {
                        return "single_song";
                    }
                    break;
                case -1354431870:
                    if (str.equals("aweme_edit")) {
                        return "aweme_to_lv";
                    }
                    break;
                case -1109843021:
                    if (str.equals("launch")) {
                        return "auto";
                    }
                    break;
                case -780236168:
                    if (str.equals("music_list")) {
                        return "aweme_music_list";
                    }
                    break;
                case -100571918:
                    if (str.equals("aweme_template")) {
                        return "aweme_same_style";
                    }
                    break;
                case 106069776:
                    if (str.equals("other")) {
                        return "other_app";
                    }
                    break;
            }
        }
        return "";
    }

    public static final boolean LJ(CreationData creationData) {
        InfiniPackData infiniPackData;
        InfiniPackData infiniPackData2;
        InfiniEditEffectData editPageEffectData;
        SlideImageTemplateModel slideImageTemplateModel;
        InfiniEditEffectData editPageEffectData2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        if (creationData.getEditContextModel().isClassicMvMode() || CreationReviewerExtKt.LLIIII(creationData, false) || (((infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) != null && (editPageEffectData2 = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData2.getEditPageSlideEffectMobModel()) != null && editPageSlideEffectMobModel.getEffect() != null) || (((infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) != null && (editPageEffectData = infiniPackData2.getEditPageEffectData()) != null && (slideImageTemplateModel = editPageEffectData.getSlideImageTemplateModel()) != null && slideImageTemplateModel.getUseImageTemplate()) || CreationReviewerExtKt.LJJJLIIL(creationData).length() > 0))) {
            return true;
        }
        return false;
    }

    public static final String LIZIZ(String str, String str2) {
        boolean z;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z || (jsonElement = GsonProtectorUtils.parse(new JsonParser(), str).getAsJsonObject().get("data")) == null || jsonElement.isJsonNull() || (jsonElement2 = jsonElement.getAsJsonObject().get(str2)) == null || jsonElement2.isJsonNull()) {
            return null;
        }
        String asString = jsonElement2.getAsString();
        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) asString, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null)) {
            return null;
        }
        return jsonElement2.getAsString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x00eb A[EDGE_INSN: B:298:0x00eb->B:49:0x00eb BREAK  A[LOOP:0: B:5:0x002a->B:304:0x002a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa A[Catch: Exception -> 0x00b3, TryCatch #7 {Exception -> 0x00b3, blocks: (B:8:0x0038, B:12:0x004d, B:16:0x005f, B:18:0x006d, B:20:0x0073, B:32:0x00a4, B:34:0x00aa, B:22:0x0079, B:24:0x0083, B:26:0x008b, B:28:0x0099, B:15:0x005b), top: B:288:0x0038 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r20, X.InterfaceC741680SwN r21) {
        /*
            Method dump skipped, instructions count: 1380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.next.GetCapCutMetadataKt.LIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, X.0SwN):void");
    }

    public static final void LJFF(CreationData creationData, int i, Boolean bool) {
        String description;
        ThirdMetaData metadata;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        ALambdaS122S0101000_18 aLambdaS122S0101000_18 = new ALambdaS122S0101000_18(i, bool, 11);
        String strLJJJJ = CreationReviewerExtKt.LJJJJ(creationData);
        HashMap<String, List<String>> map = C0TXK.LIZ;
        String strLIZJ = C0TXK.LIZJ(strLJJJJ, creationData.getMainBusinessContext());
        if (strLIZJ != null && strLIZJ.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(strLIZJ);
                aLambdaS122S0101000_18.invoke(jSONObject);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                ThirdMetaData metadata2 = creationData.getThirdPartyShare().getMetadata();
                if (metadata2 != null) {
                    description = metadata2.getDescription();
                } else {
                    description = null;
                }
                if (!TextUtils.isEmpty(description) && (metadata = creationData.getThirdPartyShare().getMetadata()) != null) {
                    metadata.setDescription(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                creationData.getShareModel().setSourceInfo(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.nex.get", "sesanc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v6, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final Anchor LIZLLL(boolean z, String str, String str2, String str3, String str4, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, String str5, CreationData creationData, Ref.ObjectRef objectRef3, String str6, UrlModel urlModel, int i) {
        int i2;
        ?? Release;
        String str7 = str2;
        int i3 = i;
        if (z) {
            i3 = 15;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str6);
        sb.append(" | 试用同款");
        String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(str, "direct_shoot")) {
            i2 = 1;
        } else {
            i2 = 4;
        }
        if (StringExtKt.isNotNullOrEmpty(str7)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str6);
            sb2.append(" | 查看同款机位");
            Release = StringBuilderCache.release(sb2);
        } else if (StringExtKt.isNotNullOrEmpty(str3)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str6);
            sb3.append(" | 试用同款");
            str7 = str3;
            Release = StringBuilderCache.release(sb3);
        } else if (str4 != null && str4.length() > 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str6);
            sb4.append(" | 查看更多内容");
            str7 = str4;
            Release = StringBuilderCache.release(sb4);
        } else {
            String str8 = (String) objectRef.element;
            if (str8 != null && str8.length() > 0) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(str6);
                sb5.append(" | 试用同款");
                String strRelease2 = StringBuilderCache.release(sb5);
                str7 = (String) objectRef.element;
                Release = strRelease2;
            } else {
                String str9 = (String) objectRef2.element;
                if (str9 != null && str9.length() > 0) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(str6);
                    sb6.append(" | 试用同款");
                    String strRelease3 = StringBuilderCache.release(sb6);
                    str7 = (String) objectRef2.element;
                    Release = strRelease3;
                } else if (str5 != null && str5.length() > 0) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(str6);
                    sb7.append(" | 看更多Ta的作品");
                    str7 = str5;
                    Release = StringBuilderCache.release(sb7);
                } else {
                    str7 = null;
                    Release = strRelease;
                }
            }
        }
        String strLJJJJ = CreationReviewerExtKt.LJJJJ(creationData);
        if (strLJJJJ != null) {
            C2268221DjV.LIZ().LJII().preloadAnchorInfo(strLJJJJ, str6, str7);
        }
        objectRef3.element = Release;
        return new Anchor(str7, i3, null, Release, urlModel, i2, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), "mate_data_add");
    }
}
