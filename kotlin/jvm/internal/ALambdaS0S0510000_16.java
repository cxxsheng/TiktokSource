package kotlin.jvm.internal;

import android.content.Intent;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenForPublishPageResultImpl;
import com.ss.android.ugc.aweme.album.api.impl.InfiniReChosenForEditPageResultImpl;
import com.ss.android.ugc.aweme.album.model.AvAlbumTab;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S0510000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public boolean z5;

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

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS0S0510000_16 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r8 = (com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer) r8
            java.lang.String r0 = "$this$infini"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r0 = r7.l3
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r6 = r0.iterator()
        Lf:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r5 = r6.next()
            com.ss.android.ugc.aweme.album.model.MyMediaModel r5 = (com.ss.android.ugc.aweme.album.model.MyMediaModel) r5
            boolean r0 = r5.isLivePhotoType()
            if (r0 == 0) goto L58
            boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumSupportLivePhoto.LIZ()
            if (r0 == 0) goto L58
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r0 = r5.x
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = r0.getVideoModel()
            if (r0 == 0) goto L58
            long r3 = r0.getDuration()
            r1 = 500(0x1f4, double:2.47E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L58
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r0 = r5.x
            if (r0 == 0) goto L58
            java.lang.Object r2 = r7.l4
            com.ss.android.ugc.aweme.album.api.impl.InfiniChosenForPublishPageResultImpl r2 = (com.ss.android.ugc.aweme.album.api.impl.InfiniChosenForPublishPageResultImpl) r2
            boolean r1 = r7.z5
            java.lang.Object r0 = r7.l2
            android.content.Intent r0 = (android.content.Intent) r0
            r2.getClass()
            com.ss.android.ugc.aweme.services.composer.editor.PackComposer r1 = com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl.LJI(r5, r1, r0)
            java.util.List r0 = r8.getPacks()
            r0.add(r1)
            goto Lf
        L58:
            kotlin.jvm.internal.ALambdaS482S0200000_9 r2 = new kotlin.jvm.internal.ALambdaS482S0200000_9
            java.lang.Object r1 = r7.l3
            java.util.List r1 = (java.util.List) r1
            r0 = 7
            r2.<init>(r5, r1, r0)
            r8.pack(r2)
            goto Lf
        L66:
            java.lang.String r0 = "photo_select"
            r8.setEnterFrom(r0)
            java.lang.Object r0 = r7.l0
            java.lang.Integer r0 = (java.lang.Integer) r0
            r8.setAlbumReselectCode(r0)
            java.lang.Object r0 = r7.l3
            java.util.List r0 = (java.util.List) r0
            int r0 = r0.size()
            r4 = 1
            if (r0 <= r4) goto Lc0
            java.lang.Object r0 = r7.l3
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r3 = r0.iterator()
        L85:
            boolean r0 = r3.hasNext()
            r2 = 0
            if (r0 == 0) goto Lc0
            java.lang.Object r1 = r3.next()
            r0 = r1
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = (com.ss.android.ugc.aweme.mediachoose.helper.MediaModel) r0
            boolean r0 = r0.isVideoType()
            if (r0 == 0) goto L85
            if (r1 == 0) goto Lc0
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.services.composer.editor.Audio r0 = (com.ss.android.ugc.aweme.services.composer.editor.Audio) r0
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r0.getPreparedMusic()
            if (r0 != 0) goto Lb7
        La7:
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.services.composer.editor.Audio r0 = (com.ss.android.ugc.aweme.services.composer.editor.Audio) r0
            if (r0 == 0) goto Lb1
            java.lang.String r2 = r0.getAutoLoadMusicId()
        Lb1:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto Lc0
        Lb7:
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.services.composer.editor.Audio r0 = (com.ss.android.ugc.aweme.services.composer.editor.Audio) r0
            if (r0 == 0) goto Lc0
            r0.setVoiceVolumeDisable(r4)
        Lc0:
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.services.composer.editor.Audio r0 = (com.ss.android.ugc.aweme.services.composer.editor.Audio) r0
            r8.audio(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S0510000_16.invoke$0(kotlin.jvm.internal.ALambdaS0S0510000_16, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS0S0510000_16 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r8 = (com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer) r8
            java.lang.String r0 = "$this$infini"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r0 = r7.l3
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r6 = r0.iterator()
        Lf:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r5 = r6.next()
            com.ss.android.ugc.aweme.album.model.MyMediaModel r5 = (com.ss.android.ugc.aweme.album.model.MyMediaModel) r5
            boolean r0 = r5.isLivePhotoType()
            if (r0 == 0) goto L58
            boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumSupportLivePhoto.LIZ()
            if (r0 == 0) goto L58
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r0 = r5.x
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = r0.getVideoModel()
            if (r0 == 0) goto L58
            long r3 = r0.getDuration()
            r1 = 500(0x1f4, double:2.47E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L58
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r0 = r5.x
            if (r0 == 0) goto L58
            java.lang.Object r2 = r7.l4
            com.ss.android.ugc.aweme.album.api.impl.InfiniReChosenForEditPageResultImpl r2 = (com.ss.android.ugc.aweme.album.api.impl.InfiniReChosenForEditPageResultImpl) r2
            boolean r1 = r7.z5
            java.lang.Object r0 = r7.l2
            android.content.Intent r0 = (android.content.Intent) r0
            r2.getClass()
            com.ss.android.ugc.aweme.services.composer.editor.PackComposer r1 = com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl.LJI(r5, r1, r0)
            java.util.List r0 = r8.getPacks()
            r0.add(r1)
            goto Lf
        L58:
            kotlin.jvm.internal.ALambdaS482S0200000_9 r2 = new kotlin.jvm.internal.ALambdaS482S0200000_9
            java.lang.Object r1 = r7.l3
            java.util.List r1 = (java.util.List) r1
            r0 = 9
            r2.<init>(r5, r1, r0)
            r8.pack(r2)
            goto Lf
        L67:
            java.lang.String r0 = "photo_select"
            r8.setEnterFrom(r0)
            java.lang.Object r0 = r7.l0
            java.lang.Integer r0 = (java.lang.Integer) r0
            r8.setAlbumReselectCode(r0)
            java.lang.Object r0 = r7.l3
            java.util.List r0 = (java.util.List) r0
            int r0 = r0.size()
            r4 = 1
            if (r0 <= r4) goto Lc1
            java.lang.Object r0 = r7.l3
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r3 = r0.iterator()
        L86:
            boolean r0 = r3.hasNext()
            r2 = 0
            if (r0 == 0) goto Lc1
            java.lang.Object r1 = r3.next()
            r0 = r1
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = (com.ss.android.ugc.aweme.mediachoose.helper.MediaModel) r0
            boolean r0 = r0.isVideoType()
            if (r0 == 0) goto L86
            if (r1 == 0) goto Lc1
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.services.composer.editor.Audio r0 = (com.ss.android.ugc.aweme.services.composer.editor.Audio) r0
            if (r0 == 0) goto La8
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r0.getPreparedMusic()
            if (r0 != 0) goto Lb8
        La8:
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.services.composer.editor.Audio r0 = (com.ss.android.ugc.aweme.services.composer.editor.Audio) r0
            if (r0 == 0) goto Lb2
            java.lang.String r2 = r0.getAutoLoadMusicId()
        Lb2:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto Lc1
        Lb8:
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.services.composer.editor.Audio r0 = (com.ss.android.ugc.aweme.services.composer.editor.Audio) r0
            if (r0 == 0) goto Lc1
            r0.setVoiceVolumeDisable(r4)
        Lc1:
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.services.composer.editor.Audio r0 = (com.ss.android.ugc.aweme.services.composer.editor.Audio) r0
            r8.audio(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S0510000_16.invoke$1(kotlin.jvm.internal.ALambdaS0S0510000_16, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0510000_16 aLambdaS0S0510000_16, Object obj) {
        String str;
        String strLJJLIIIIJ;
        String key;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS0S0510000_16.z5) {
            str = "album_content_detail";
        } else {
            str = "album_panel";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("in_detail", aLambdaS0S0510000_16.z5 ? 1 : 0);
        creativeMobEvent.appendParam("from_status", ((LivePhotoMode) aLambdaS0S0510000_16.l1).getDesc());
        creativeMobEvent.appendParam("to_status", ((LivePhotoMode) aLambdaS0S0510000_16.l4).getDesc());
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS0S0510000_16.l3;
        if (shortVideoContext != null) {
            strLJJLIIIIJ = MobUtilsKt.LJJLIIIIJ(shortVideoContext);
        } else {
            strLJJLIIIIJ = "";
        }
        creativeMobEvent.appendParam("tab_name", strLJJLIIIIJ);
        AvAlbumTab avAlbumTab = (AvAlbumTab) aLambdaS0S0510000_16.l0;
        if (avAlbumTab != null) {
            key = avAlbumTab.getKey();
        } else {
            key = null;
        }
        creativeMobEvent.appendParam("album_tab_name", key);
        if (((MyMediaModel) aLambdaS0S0510000_16.l2).isLivePhotoType()) {
            str2 = "live_photo";
        } else {
            str2 = UGCMonitor.TYPE_PHOTO;
        }
        creativeMobEvent.appendParam("content_type", str2);
        if (((MyMediaModel) aLambdaS0S0510000_16.l2).isLivePhotoType()) {
            creativeMobEvent.appendParam("live_content_type", "live");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0510000_16(List list, List<MyMediaModel> list2, InfiniReChosenForEditPageResultImpl infiniReChosenForEditPageResultImpl, boolean z, Intent intent, Integer num, Audio audio) {
        super(1);
        this.$t = audio;
        this.l3 = list;
        this.l4 = list2;
        this.z5 = infiniReChosenForEditPageResultImpl;
        this.l2 = z;
        this.l0 = intent;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0510000_16(List list, List<MyMediaModel> list2, InfiniChosenForPublishPageResultImpl infiniChosenForPublishPageResultImpl, boolean z, Intent intent, Integer num, Audio audio) {
        super(1);
        this.$t = audio;
        this.l3 = list;
        this.l4 = list2;
        this.z5 = infiniChosenForPublishPageResultImpl;
        this.l2 = z;
        this.l0 = intent;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0510000_16(boolean z, LivePhotoMode livePhotoMode, LivePhotoMode livePhotoMode2, ShortVideoContext shortVideoContext, AvAlbumTab avAlbumTab, MyMediaModel myMediaModel, int i) {
        super(1);
        this.$t = i;
        this.z5 = z;
        this.l1 = livePhotoMode;
        this.l4 = livePhotoMode2;
        this.l3 = shortVideoContext;
        this.l0 = avAlbumTab;
        this.l2 = myMediaModel;
    }
}
