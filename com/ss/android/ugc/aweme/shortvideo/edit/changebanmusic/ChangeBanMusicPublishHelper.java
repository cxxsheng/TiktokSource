package com.ss.android.ugc.aweme.shortvideo.edit.changebanmusic;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.changemusic.EditMusicStruct;
import com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChangeBanMusicPublishHelper {
    public static final /* synthetic */ int LJII = 0;
    public FragmentActivity LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public EditMusicStruct LJ;
    public EditOriginalAudioStruct LJFF;
    public int LJI;

    public final void LIZIZ(FragmentActivity fragmentActivity) {
        AVServiceImpl.LIZIZ().showChangeBanMusicPublishFailedPopwindow(fragmentActivity, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(androidx.fragment.app.FragmentActivity r13, android.content.Intent r14) throws java.lang.NumberFormatException {
        /*
            r12 = this;
            java.lang.String r2 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r2)
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "key_change_ban_music"
            r3 = 0
            boolean r0 = r14.getBooleanExtra(r0, r3)
            if (r0 != 0) goto L14
            return r3
        L14:
            r12.LIZ = r13
            java.lang.String r0 = "key_change_ban_music_aweme_id"
            java.lang.String r0 = r14.getStringExtra(r0)
            r12.LIZJ = r0
            java.lang.String r0 = "key_change_ban_music_video_id"
            java.lang.String r0 = r14.getStringExtra(r0)
            r12.LIZLLL = r0
            java.lang.String r0 = "key_change_ban_music_aweme_cover"
            java.lang.String r0 = r14.getStringExtra(r0)
            r12.LIZIZ = r0
            java.lang.String r0 = "key_change_ban_music_struct"
            android.os.Parcelable r0 = r14.getParcelableExtra(r0)
            com.ss.android.ugc.aweme.changemusic.EditMusicStruct r0 = (com.ss.android.ugc.aweme.changemusic.EditMusicStruct) r0
            r12.LJ = r0
            java.lang.String r0 = "key_change_ban_voice_struct"
            android.os.Parcelable r0 = r14.getParcelableExtra(r0)
            com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct r0 = (com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct) r0
            r12.LJFF = r0
            com.ss.android.ugc.aweme.services.IAVServiceProxy r0 = com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(r3)
            X.0SIU r1 = r0.getMainAwemeService()
            java.lang.String r0 = r12.LIZJ
            X.0ksg r1 = (X.C1340590ksg) r1
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r1.LIZ(r0)
            r1 = 1
            if (r5 == 0) goto Ld1
            boolean r0 = r5.isMusicInvalidAndShouldTell()
            if (r0 != r1) goto Ld1
            r0 = 1
        L5c:
            r4 = 2
            if (r0 == 0) goto Lbb
            r0 = 1
        L60:
            r12.LJI = r0
            java.lang.String r0 = r12.LIZJ
            if (r0 == 0) goto Ld3
            java.lang.String r0 = r12.LIZLLL
            if (r0 == 0) goto Ld3
            java.lang.String r0 = r12.LIZIZ
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.changemusic.EditMusicStruct r0 = r12.LJ
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.services.IAVServiceProxy r3 = com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(r3)
            X.0SIU r2 = r3.getMainAwemeService()
            java.lang.String r0 = r12.LIZJ
            X.0ksg r2 = (X.C1340590ksg) r2
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r2.LIZ(r0)
            if (r2 == 0) goto L90
            r2.setMusicEditStatus(r4)
            X.0SIU r0 = r3.getMainAwemeService()
            X.0ksg r0 = (X.C1340590ksg) r0
            r0.LIZJ(r2)
        L90:
            java.lang.String r0 = r12.LIZJ
            if (r0 == 0) goto Lb8
            long r4 = java.lang.Long.parseLong(r0)
        L98:
            java.lang.String r6 = r12.LIZLLL
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            com.ss.android.ugc.aweme.changemusic.EditMusicStruct r7 = r12.LJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct r8 = r12.LJFF
            int r9 = r12.LJI
            kotlin.jvm.internal.ALambdaS501S0200000_28 r10 = new kotlin.jvm.internal.ALambdaS501S0200000_28
            r0 = 68
            r10.<init>(r3, r12, r0)
            kotlin.jvm.internal.ALambdaS912S0100000_28 r11 = new kotlin.jvm.internal.ALambdaS912S0100000_28
            r0 = 354(0x162, float:4.96E-43)
            r11.<init>(r12, r0)
            X.C529290Kia.LIZ(r4, r6, r7, r8, r9, r10, r11)
            return r1
        Lb8:
            r4 = 0
            goto L98
        Lbb:
            if (r5 == 0) goto Lcf
            boolean r0 = r5.isNoRightAndShouldTell()
            if (r0 != r1) goto Lc5
            r0 = 2
            goto L60
        Lc5:
            com.ss.ugc.aweme.MusicEditButton r0 = r5.musicEditButton
            if (r0 == 0) goto Lcf
            boolean r0 = r0.inMusicEditExpire
            if (r0 != r1) goto Lcf
            r0 = 3
            goto L60
        Lcf:
            r0 = 0
            goto L60
        Ld1:
            r0 = 0
            goto L5c
        Ld3:
            androidx.fragment.app.FragmentActivity r0 = r12.LIZ
            if (r0 != 0) goto Ldb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = 0
        Ldb:
            r12.LIZIZ(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.changebanmusic.ChangeBanMusicPublishHelper.LIZLLL(androidx.fragment.app.FragmentActivity, android.content.Intent):boolean");
    }

    public static void LIZJ(final int i, final int i2, final String str, final String str2, final String str3, final boolean z) {
        CreativeMonitorExperiment.LJII("music_edit_request_success_rate", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.changebanmusic.ChangeBanMusicPublishHelper$monitorStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("errorCode", i);
                creativeMobEvent.appendParam("errorDesc", str);
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, i2);
                creativeMobEvent.appendParam("enterMethod", str2);
                creativeMobEvent.appendParam("aweme_id", str3);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final int r21, final java.lang.String r22, java.lang.String r23, final java.lang.String r24, final java.lang.String r25, final com.ss.android.ugc.aweme.changemusic.EditMusicStruct r26, com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct r27) {
        /*
            r20 = this;
            r9 = r22
            r7 = r20
            if (r9 == 0) goto L9c
            r14 = r23
            if (r14 == 0) goto L9c
            r7.LIZJ = r9
            r7.LIZLLL = r14
            r10 = r24
            r7.LIZIZ = r10
            r11 = r26
            r7.LJ = r11
            r2 = r27
            r7.LJFF = r2
            r3 = 0
            com.ss.android.ugc.aweme.services.IAVServiceProxy r5 = com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(r3)
            X.0SIU r0 = r5.getMainAwemeService()
            X.0ksg r0 = (X.C1340590ksg) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r0.LIZ(r9)
            r4 = 1
            if (r6 == 0) goto L9a
            boolean r0 = r6.isMusicInvalidAndShouldTell()
            if (r0 != r4) goto L9a
            r0 = 1
        L33:
            r1 = 2
            if (r0 != 0) goto L3f
            if (r6 == 0) goto L98
            boolean r0 = r6.isNoRightAndShouldTell()
            if (r0 != r4) goto L8e
            r4 = 2
        L3f:
            r7.LJI = r4
            if (r6 == 0) goto L5e
            r6.setMusicEditStatus(r1)
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r6.getStatus()
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.feed.model.AwemeStatus$ReviewResult r0 = r0.getReviewResult()
            if (r0 == 0) goto L55
            r0.setReviewStatus(r3)
        L55:
            X.0SIU r0 = r5.getMainAwemeService()
            X.0ksg r0 = (X.C1340590ksg) r0
            r0.LIZJ(r6)
        L5e:
            X.0LTH r1 = new X.0LTH
            com.ss.android.ugc.aweme.event.MusicEditStatus r0 = com.ss.android.ugc.aweme.event.MusicEditStatus.EDITING
            int r0 = r0.getValue()
            r1.<init>(r9, r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
            long r12 = java.lang.Long.parseLong(r9)
            int r3 = r7.LJI
            com.ss.android.ugc.aweme.shortvideo.edit.changebanmusic.ChangeBanMusicPublishHelper$editAwemeMusic$5 r4 = new com.ss.android.ugc.aweme.shortvideo.edit.changebanmusic.ChangeBanMusicPublishHelper$editAwemeMusic$5
            r8 = r25
            r5 = r21
            r4.<init>()
            kotlin.jvm.internal.ALambdaS43S2100000_28 r1 = new kotlin.jvm.internal.ALambdaS43S2100000_28
            r0 = 1
            r1.<init>(r7, r8, r9, r0)
            r15 = r11
            r16 = r2
            r17 = r3
            r18 = r4
            r19 = r1
            X.C529290Kia.LIZ(r12, r14, r15, r16, r17, r18, r19)
            return
        L8e:
            com.ss.ugc.aweme.MusicEditButton r0 = r6.musicEditButton
            if (r0 == 0) goto L98
            boolean r0 = r0.inMusicEditExpire
            if (r0 != r4) goto L98
            r4 = 3
            goto L3f
        L98:
            r4 = 0
            goto L3f
        L9a:
            r0 = 0
            goto L33
        L9c:
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Laa
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
        La6:
            r7.LIZIZ(r1)
            return
        Laa:
            r1 = 0
            goto La6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.changebanmusic.ChangeBanMusicPublishHelper.LIZ(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.changemusic.EditMusicStruct, com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct):void");
    }
}
