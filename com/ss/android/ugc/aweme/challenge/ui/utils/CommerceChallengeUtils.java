package com.ss.android.ugc.aweme.challenge.ui.utils;

import X.C0G0D;
import X.C2249061Cth;
import X.C544300LGf;
import X.C701360RWh;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.challenge.ui.ab.ChallengeButtonLinkAb;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.ChallengeExtraAttrStruct;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CommerceChallengeUtils {
    public static final Companion LIZ = new Companion();

    /* loaded from: classes22.dex */
    public static final class Companion {
        public static boolean LJII(Challenge challenge) {
            if (challenge != null && challenge.isCommerce() && challenge.shouldUseCommerceCamera() && !TextUtils.isEmpty(challenge.getDynamicCameraSchema())) {
                return true;
            }
            return false;
        }

        public static boolean LJIIIIZZ(Challenge challenge) {
            if (challenge != null && challenge.isCommerce() && challenge.shouldUseCommerceCamera() && TextUtils.isEmpty(challenge.getDynamicCameraSchema())) {
                return true;
            }
            return false;
        }

        public static C701360RWh LJI(Challenge challenge) {
            String id;
            Music music;
            String stickerText;
            List<TaskMentionedUser> mentionedUsers;
            List<Music> connectMusics;
            List<Integer> optionalMaterials = null;
            if (challenge == null || challenge.getCommerceChallengeTask() == null) {
                return null;
            }
            CommerceChallengeTask commerceChallengeTask = challenge.getCommerceChallengeTask();
            if (commerceChallengeTask != null) {
                id = commerceChallengeTask.getId();
            } else {
                id = null;
            }
            String stickerId = challenge.getStickerId();
            if (!CollectionUtils.isEmpty(challenge.getConnectMusics()) && (connectMusics = challenge.getConnectMusics()) != null) {
                music = connectMusics.get(0);
            } else {
                music = null;
            }
            String mvId = challenge.getMvId();
            CommerceChallengeTask commerceChallengeTask2 = challenge.getCommerceChallengeTask();
            String str = "";
            if (commerceChallengeTask2 == null || (stickerText = commerceChallengeTask2.getStickerText()) == null) {
                stickerText = "";
            }
            ArrayList arrayList = new ArrayList();
            String challengeName = challenge.getChallengeName();
            if (challengeName != null) {
                str = challengeName;
            }
            arrayList.add(str);
            CommerceChallengeTask commerceChallengeTask3 = challenge.getCommerceChallengeTask();
            if (commerceChallengeTask3 != null) {
                mentionedUsers = commerceChallengeTask3.getMentionedUsers();
            } else {
                mentionedUsers = null;
            }
            CommerceChallengeTask commerceChallengeTask4 = challenge.getCommerceChallengeTask();
            if (commerceChallengeTask4 != null) {
                optionalMaterials = commerceChallengeTask4.getOptionalMaterials();
            }
            return new C701360RWh(id, stickerId, music, null, mvId, stickerText, arrayList, mentionedUsers, optionalMaterials);
        }

        public static String LJIIIZ(int i, String str, String str2) {
            if (!TextUtils.isEmpty(str2) && i > 0 && !TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("&activity_video_type=");
                sb.append(i);
                sb.append("&activity_extra_json=");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                Uri uri = Uri.parse(strRelease);
                if (uri != null && uri.isHierarchical()) {
                    return strRelease;
                }
            }
            return str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x011f  */
        /* JADX WARN: Type inference failed for: r14v3, types: [android.content.Context] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(android.app.Activity r14, com.ss.android.ugc.aweme.discover.model.Challenge r15, kotlin.coroutines.Continuation<? super java.lang.Boolean> r16) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 312
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.Companion.LIZ(android.app.Activity, com.ss.android.ugc.aweme.discover.model.Challenge, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public static RecordConfig.Builder LIZIZ(IExternalService iExternalService, Activity activity, Challenge challenge, String str) {
            Boolean boolValueOf;
            ChallengeExtraAttrStruct challengeExtraAttrStruct = challenge.extraAttrStruct;
            if (challengeExtraAttrStruct != null) {
                boolValueOf = Boolean.valueOf(challengeExtraAttrStruct.isLive());
            } else {
                boolValueOf = null;
            }
            boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            RecordConfig.Builder builder = new RecordConfig.Builder();
            builder.shootWay("challenge");
            builder.shootEnterFrom(str);
            builder.creationId(string);
            builder.challenge(challenge);
            builder.translationType(3);
            builder.musicType(1);
            builder.reshootConfig(new ReshootConfig(true, Boolean.FALSE));
            builder.trackingParams(C544300LGf.LIZJ(activity.getIntent()));
            if (zLIZLLL && ChallengeButtonLinkAb.LIZ()) {
                builder.defaultTab(2);
            }
            IAVPublishService iAVPublishServicePublishService = iExternalService.publishService();
            iAVPublishServicePublishService.addChallenge(challenge);
            CommerceChallengeUtils.LIZ.getClass();
            iAVPublishServicePublishService.addAVNationalTaskTips(LJI(challenge));
            return builder;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x015a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZJ(android.app.Activity r13, com.ss.android.ugc.aweme.discover.model.Challenge r14, java.lang.String r15, kotlin.coroutines.Continuation r16) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 361
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.Companion.LIZJ(android.app.Activity, com.ss.android.ugc.aweme.discover.model.Challenge, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0042 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00da  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x014f  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0158 A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LJFF(android.app.Activity r22, java.lang.String r23, java.lang.String r24, kotlin.coroutines.Continuation r25) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 358
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.Companion.LJFF(android.app.Activity, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public static boolean LIZLLL(boolean z, String schema, Context context, String challengeId, Activity activity) {
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(challengeId, "challengeId");
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (z && schema.length() > 0) {
                User curUser = AccountProxyService.userService().getCurUser();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(challengeId);
                sb.append('_');
                sb.append(curUser.getUid());
                String str = String.format("challenge_retain_window_has_show_%s", Arrays.copyOf(new Object[]{StringBuilderCache.release(sb)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                if (!KevaSpAopHook.getSharedPreferences(context, "commerce_challenge_show_window", 0).getBoolean(str, false)) {
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJI(activity, schema);
                    User curUser2 = AccountProxyService.userService().getCurUser();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(challengeId);
                    sb2.append('_');
                    sb2.append(curUser2.getUid());
                    String str2 = String.format("challenge_retain_window_has_show_%s", Arrays.copyOf(new Object[]{StringBuilderCache.release(sb2)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "commerce_challenge_show_window", 0).edit();
                    editorEdit.putBoolean(str2, true);
                    editorEdit.apply();
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00f5  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LJ(java.lang.String r19, android.app.Activity r20, android.os.Bundle r21, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, kotlin.Unit> r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 262
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.Companion.LJ(java.lang.String, android.app.Activity, android.os.Bundle, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
