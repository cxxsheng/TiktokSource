package com.bytedance.ies.ui_for_d.viewModel;

import X.C2186721AbL;
import X.C2186741AbN;
import X.C2187041Abr;
import X.InterfaceC2186311Aag;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureDataModel;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS96S1000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class ProfileNaviPublishViewModel extends BaseJediViewModel<ProfileNaviPublishState> {
    public final void cl1() {
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(69));
    }

    public final void el1() {
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(70));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ProfileNaviPublishState("", null, "", "", "", "", "", null, null, null, null, 0, false, null, null, null, null, null, null, false, null, null, null, null, null, null, false);
    }

    public final void il1() {
        InterfaceC2186311Aag interfaceC2186311AagLIZJ;
        final String strLIZ;
        InterfaceC2186311Aag interfaceC2186311AagLIZJ2;
        Effect effectLIZ;
        C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
        if (c2187041Abr != null && (interfaceC2186311AagLIZJ = c2187041Abr.LIZJ()) != null) {
            final String strLIZIZ = interfaceC2186311AagLIZJ.LIZIZ();
            C2187041Abr c2187041Abr2 = C2186741AbN.LIZJ;
            if (c2187041Abr2 == null || (interfaceC2186311AagLIZJ2 = c2187041Abr2.LIZJ()) == null || (effectLIZ = interfaceC2186311AagLIZJ2.LIZ()) == null || (strLIZ = C2186721AbL.LIZ(effectLIZ)) == null) {
                strLIZ = "";
            }
            setStateImmediate(new Function1<ProfileNaviPublishState, ProfileNaviPublishState>() { // from class: com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishViewModel$setEmotionInfo$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ ProfileNaviPublishState invoke(ProfileNaviPublishState profileNaviPublishState) {
                    ProfileNaviPublishState setStateImmediate = profileNaviPublishState;
                    Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
                    return setStateImmediate.copy(setStateImmediate.avatarPicLocalPath, setStateImmediate.bodyPicBitmap, setStateImmediate.videoPath, strLIZIZ, strLIZ, setStateImmediate.otherUserId, setStateImmediate.otherUserSecId, setStateImmediate.otherNickname, setStateImmediate.backgroundName, setStateImmediate.actionName, setStateImmediate.musicId, setStateImmediate.enterFrom, setStateImmediate.enterPublishPage, setStateImmediate.effectList, setStateImmediate.activityVideoType, setStateImmediate.landingFriendPageFlag, setStateImmediate.anchorInfo, setStateImmediate.actionPoseApplyKey, setStateImmediate.activityExtraJson, setStateImmediate.hidePublishToDaily, setStateImmediate.missionInfoJson, setStateImmediate.publishButtonTitle, setStateImmediate.dailyHint, setStateImmediate.checkDaily, setStateImmediate.autoSave, setStateImmediate.previewHint, setStateImmediate.enableDailyForce);
                }
            });
        }
    }

    public static List dl1() {
        InterfaceC2186311Aag interfaceC2186311AagLIZJ;
        C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
        if (c2187041Abr != null && (interfaceC2186311AagLIZJ = c2187041Abr.LIZJ()) != null) {
            Effect effectLIZ = interfaceC2186311AagLIZJ.LIZ();
            Intrinsics.checkNotNullParameter(effectLIZ, "<this>");
            try {
                String string = JSONObjectProtectorUtils.getString(new JSONObject(effectLIZ.getExtra()), "hashtags");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSplit$default) {
                    if (!StringsKt__StringsKt.isBlank((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ui_.ut.EffectUtilsKt", "getHashtagsForEmotion", "java/lang/Exception", ProfileManager.VERSION);
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void gl1(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        setStateImmediate(new ALambdaS96S1000000_46(path, 6));
    }

    public final void hl1(Bitmap bitmap) {
        setStateImmediate(new ALambdaS930S0100000_46(bitmap, 66));
    }

    public final void jl1(ArrayList<ProfileNaviFeatureDataModel> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        setStateImmediate(new ALambdaS930S0100000_46((ArrayList) list, (ArrayList<ProfileNaviFeatureDataModel>) 67));
    }

    public final void ll1(String str) {
        setState(new ALambdaS96S1000000_46(str, 7));
    }

    public final void ml1(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        setStateImmediate(new ALambdaS96S1000000_46(path, 8));
    }

    public static void fl1(int i, long j, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Keva repo = Keva.getRepo("clonex_kv_store");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("place_holder_publish_with_emotion_");
                        sb.append(j);
                        repo.storeString(StringBuilderCache.release(sb), path);
                        return;
                    }
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("place_holder_publish_");
                sb2.append(j);
                repo.storeString(StringBuilderCache.release(sb2), path);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("place_holder_editor_with_emotion_");
            sb3.append(j);
            repo.storeString(StringBuilderCache.release(sb3), path);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("place_holder_editor_");
        sb4.append(j);
        repo.storeString(StringBuilderCache.release(sb4), path);
    }

    public final void kl1(final String videoPath, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7) {
        final int i = 1;
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        setStateImmediate(new Function1<ProfileNaviPublishState, ProfileNaviPublishState>() { // from class: com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishViewModel$setMultiRolesInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ProfileNaviPublishState invoke(ProfileNaviPublishState profileNaviPublishState) {
                ProfileNaviPublishState setStateImmediate = profileNaviPublishState;
                Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
                return setStateImmediate.copy(setStateImmediate.avatarPicLocalPath, setStateImmediate.bodyPicBitmap, videoPath, setStateImmediate.emotionIconUrl, setStateImmediate.emotionText, str, str2, str3, str6, str4, str7, i, setStateImmediate.enterPublishPage, setStateImmediate.effectList, setStateImmediate.activityVideoType, setStateImmediate.landingFriendPageFlag, setStateImmediate.anchorInfo, str5, setStateImmediate.activityExtraJson, setStateImmediate.hidePublishToDaily, setStateImmediate.missionInfoJson, setStateImmediate.publishButtonTitle, setStateImmediate.dailyHint, setStateImmediate.checkDaily, setStateImmediate.autoSave, setStateImmediate.previewHint, setStateImmediate.enableDailyForce);
            }
        });
    }
}
