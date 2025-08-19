package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS1S3310000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;
    public boolean z6;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS1S3310000_9 r14, java.lang.Object r15) {
        /*
            com.ss.android.ugc.aweme.services.IExternalService r15 = (com.ss.android.ugc.aweme.services.IExternalService) r15
            java.lang.String r0 = "$this$execute"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            kotlin.jvm.internal.ALambdaS1S3210000_9 r0 = new kotlin.jvm.internal.ALambdaS1S3210000_9
            boolean r1 = r14.z6
            java.lang.Object r2 = r14.l5
            com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment r2 = (com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment) r2
            java.lang.String r3 = r14.s2
            java.lang.String r4 = r14.s0
            java.lang.String r5 = r14.s1
            java.lang.Object r6 = r14.l4
            com.ss.android.ugc.aweme.music.model.Music r6 = (com.ss.android.ugc.aweme.music.model.Music) r6
            r7 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            com.ss.android.ugc.aweme.services.composer.common.Creation r1 = com.ss.android.ugc.aweme.services.composer.common.CreationDslKt.creation(r0)
            X.1Cz3 r5 = X.C2252381Cz3.LIZIZ
            com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService r4 = r5.LJ()
            java.lang.Object r0 = r14.l3
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            r3 = 0
            if (r0 == 0) goto Le1
            java.lang.String r2 = r0.getAid()
        L32:
            com.ss.ugc.aweme.creation.BizData r0 = r1.getBizData()
            if (r0 == 0) goto L3c
            java.lang.String r3 = r0.getShootWay()
        L3c:
            com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService$EnterFrom r0 = com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService.EnterFrom.PROP_AS_TEMPLATE_OR_IMAGE_TEMPLATE
            boolean r0 = r4.LJ(r2, r3, r0)
            java.lang.String r3 = "requireActivity(...)"
            if (r0 == 0) goto L97
            X.0LCn r6 = r5.LIZLLL()
            com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig r5 = new com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig
            com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType r4 = com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType.FOLLOW_SHOOT
            com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType r2 = com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType.FOLLOW_SHOOT
            com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType r0 = com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType.FOLLOW_SHOOT
            r5.<init>(r4, r2, r0)
            r0 = 0
            r6.LJII(r1, r5, r0)
            java.lang.Object r0 = r14.l5
            com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment r0 = (com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment) r0
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L97
            java.lang.Object r0 = r14.l5
            com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment r0 = (com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment) r0
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L97
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L97
            r0 = 813(0x32d, float:1.139E-42)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r0 = kotlin.jvm.internal.AFLambdaS365S0000000_12.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r0 = (kotlin.jvm.internal.AFLambdaS365S0000000_12) r0
            com.ss.android.ugc.aweme.services.composer.common.StartPage r0 = com.ss.android.ugc.aweme.services.composer.common.CreationDslKt.startPage(r0)
            r1.setStartPage(r0)
            com.ss.android.ugc.aweme.services.composer.IComposerService r2 = r15.composerService()
            java.lang.Object r0 = r14.l5
            com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment r0 = (com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment) r0
            androidx.fragment.app.FragmentActivity r0 = r0.requireActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            r2.start(r0, r1)
        L94:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L97:
            java.lang.Object r0 = r14.l5
            com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment r0 = (com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment) r0
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L94
            java.lang.Object r0 = r14.l5
            com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment r0 = (com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment) r0
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L94
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L94
            com.ss.android.ugc.aweme.services.composer.IComposerService r4 = r15.composerService()
            java.lang.Object r0 = r14.l5
            com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment r0 = (com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment) r0
            androidx.fragment.app.FragmentActivity r5 = r0.requireActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            com.ss.ugc.aweme.creation.album.AlbumComposer r6 = r1.getAlbum()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            com.ss.ugc.aweme.EditorComposer r7 = r1.getInfiniEditor()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            com.ss.ugc.aweme.creation.publish.PublishComposer r8 = r1.getPublish()
            com.ss.ugc.aweme.creation.BizData r9 = r1.getBizData()
            r10 = 0
            r14 = 288(0x120, float:4.04E-43)
            r11 = r10
            r12 = r10
            r13 = r10
            r15 = r10
            com.ss.android.ugc.aweme.services.composer.IComposerService.DefaultImpls.startAlbum$default(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            goto L94
        Le1:
            r2 = r3
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S3310000_9.invoke$0(kotlin.jvm.internal.ALambdaS1S3310000_9, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS1S3310000_9 r14, java.lang.Object r15) {
        /*
            com.ss.android.ugc.aweme.services.IExternalService r15 = (com.ss.android.ugc.aweme.services.IExternalService) r15
            java.lang.String r0 = "$this$execute"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            kotlin.jvm.internal.ALambdaS1S3210000_9 r0 = new kotlin.jvm.internal.ALambdaS1S3210000_9
            boolean r1 = r14.z6
            java.lang.Object r2 = r14.l5
            com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment r2 = (com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment) r2
            java.lang.String r3 = r14.s2
            java.lang.String r4 = r14.s0
            java.lang.String r5 = r14.s1
            java.lang.Object r6 = r14.l4
            com.ss.android.ugc.aweme.music.model.Music r6 = (com.ss.android.ugc.aweme.music.model.Music) r6
            r7 = 1
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            com.ss.android.ugc.aweme.services.composer.common.Creation r1 = com.ss.android.ugc.aweme.services.composer.common.CreationDslKt.creation(r0)
            X.1Cz3 r5 = X.C2252381Cz3.LIZIZ
            com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService r4 = r5.LJ()
            java.lang.Object r0 = r14.l3
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            r3 = 0
            if (r0 == 0) goto Le1
            java.lang.String r2 = r0.getAid()
        L32:
            com.ss.ugc.aweme.creation.BizData r0 = r1.getBizData()
            if (r0 == 0) goto L3c
            java.lang.String r3 = r0.getShootWay()
        L3c:
            com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService$EnterFrom r0 = com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService.EnterFrom.PROP_AS_TEMPLATE_OR_IMAGE_TEMPLATE
            boolean r0 = r4.LJ(r2, r3, r0)
            java.lang.String r3 = "requireActivity(...)"
            if (r0 == 0) goto L97
            X.0LCn r6 = r5.LIZLLL()
            com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig r5 = new com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig
            com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType r4 = com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType.FOLLOW_SHOOT
            com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType r2 = com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType.FOLLOW_SHOOT
            com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType r0 = com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType.FOLLOW_SHOOT
            r5.<init>(r4, r2, r0)
            r0 = 0
            r6.LJII(r1, r5, r0)
            java.lang.Object r0 = r14.l5
            com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment r0 = (com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment) r0
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L97
            java.lang.Object r0 = r14.l5
            com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment r0 = (com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment) r0
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L97
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L97
            r0 = 814(0x32e, float:1.14E-42)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r0 = kotlin.jvm.internal.AFLambdaS365S0000000_12.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r0 = (kotlin.jvm.internal.AFLambdaS365S0000000_12) r0
            com.ss.android.ugc.aweme.services.composer.common.StartPage r0 = com.ss.android.ugc.aweme.services.composer.common.CreationDslKt.startPage(r0)
            r1.setStartPage(r0)
            com.ss.android.ugc.aweme.services.composer.IComposerService r2 = r15.composerService()
            java.lang.Object r0 = r14.l5
            com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment r0 = (com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment) r0
            androidx.fragment.app.FragmentActivity r0 = r0.requireActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            r2.start(r0, r1)
        L94:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L97:
            java.lang.Object r0 = r14.l5
            com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment r0 = (com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment) r0
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L94
            java.lang.Object r0 = r14.l5
            com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment r0 = (com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment) r0
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L94
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L94
            com.ss.android.ugc.aweme.services.composer.IComposerService r4 = r15.composerService()
            java.lang.Object r0 = r14.l5
            com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment r0 = (com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment) r0
            androidx.fragment.app.FragmentActivity r5 = r0.requireActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            com.ss.ugc.aweme.creation.album.AlbumComposer r6 = r1.getAlbum()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            com.ss.ugc.aweme.EditorComposer r7 = r1.getInfiniEditor()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            com.ss.ugc.aweme.creation.publish.PublishComposer r8 = r1.getPublish()
            com.ss.ugc.aweme.creation.BizData r9 = r1.getBizData()
            r10 = 0
            r14 = 288(0x120, float:4.04E-43)
            r11 = r10
            r12 = r10
            r13 = r10
            r15 = r10
            com.ss.android.ugc.aweme.services.composer.IComposerService.DefaultImpls.startAlbum$default(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            goto L94
        Le1:
            r2 = r3
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S3310000_9.invoke$1(kotlin.jvm.internal.ALambdaS1S3310000_9, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S3310000_9(Aweme aweme, StickerPropDetailFragment stickerPropDetailFragment, boolean z, String str, String str2, String str3, Music music, int i) {
        super(1);
        this.$t = i;
        this.l3 = aweme;
        this.l5 = stickerPropDetailFragment;
        this.z6 = z;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l4 = music;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S3310000_9(Aweme aweme, HalfStickerPropDetailFragment halfStickerPropDetailFragment, boolean z, String str, String str2, String str3, Music music, int i) {
        super(1);
        this.$t = i;
        this.l3 = aweme;
        this.l5 = halfStickerPropDetailFragment;
        this.z6 = z;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l4 = music;
    }
}
