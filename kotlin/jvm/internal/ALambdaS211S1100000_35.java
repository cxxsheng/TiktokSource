package kotlin.jvm.internal;

import X.C02SC;
import X.C0SH1;
import X.C0SH4;
import X.C1758640vkx;
import X.C1758650vky;
import X.C1772090w6e;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.bytedance.android.btm.api.PageProp;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback;
import com.ss.android.ugc.aweme.services.external.ability.IAVTransformService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView;
import com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ALambdaS211S1100000_35 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS211S1100000_35(CommonLivePlayer commonLivePlayer, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = commonLivePlayer;
        this.s0 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS211S1100000_35 aLambdaS211S1100000_35) {
        DuxToast.showText((Context) aLambdaS211S1100000_35.l1, aLambdaS211S1100000_35.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS211S1100000_35 aLambdaS211S1100000_35) {
        CommonLivePlayer commonLivePlayer = (CommonLivePlayer) aLambdaS211S1100000_35.l1;
        if (commonLivePlayer != null) {
            commonLivePlayer.auditNoPast(aLambdaS211S1100000_35.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS211S1100000_35 aLambdaS211S1100000_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS211S1100000_35.s0);
        sb.append(" has created\npageInfoStack: ");
        sb.append((PageInfoStack) aLambdaS211S1100000_35.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS211S1100000_35 aLambdaS211S1100000_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS211S1100000_35.s0);
        sb.append('\n');
        sb.append("prop: ");
        sb.append((PageProp) aLambdaS211S1100000_35.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS211S1100000_35 aLambdaS211S1100000_35) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page", aLambdaS211S1100000_35.s0);
        jSONObject.put("infoStack", (PageInfoStack) aLambdaS211S1100000_35.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS211S1100000_35 aLambdaS211S1100000_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("animateAdd(true) nodeKey=");
        sb.append(aLambdaS211S1100000_35.s0);
        sb.append(" info=");
        sb.append((C1758650vky) aLambdaS211S1100000_35.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS211S1100000_35 aLambdaS211S1100000_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("animateRemove(true) nodeKey=");
        sb.append(aLambdaS211S1100000_35.s0);
        sb.append("  info=");
        sb.append((C1758640vkx) aLambdaS211S1100000_35.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS211S1100000_35 aLambdaS211S1100000_35) {
        ImPublishView imPublishView = (ImPublishView) aLambdaS211S1100000_35.l1;
        imPublishView.Q = 1;
        imPublishView.LJFF(null, aLambdaS211S1100000_35.s0);
        IMomentCameraImCallback callback = ((ImPublishView) aLambdaS211S1100000_35.l1).getCallback();
        if (callback != null) {
            callback.send(aLambdaS211S1100000_35.s0, null, false, ((ImPublishView) aLambdaS211S1100000_35.l1).Q, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS211S1100000_35 aLambdaS211S1100000_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS211S1100000_35.s0);
        sb.append('\n');
        sb.append("prop: ");
        sb.append((PageProp) aLambdaS211S1100000_35.l1);
        sb.append('\n');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS211S1100000_35 aLambdaS211S1100000_35) {
        File httpCacheDir = BdpRequestHelper.INSTANCE.getHttpCacheDir((Context) aLambdaS211S1100000_35.l1, aLambdaS211S1100000_35.s0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear ");
        sb.append(httpCacheDir.getAbsolutePath());
        BdpLogger.i("BdpRequestModule", StringBuilderCache.release(sb));
        IOUtils.clearDir(httpCacheDir);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS211S1100000_35 aLambdaS211S1100000_35) {
        if (!TextUtils.isEmpty(aLambdaS211S1100000_35.s0)) {
            String str = aLambdaS211S1100000_35.s0;
            final IAVTransformService.ITransformCallback iTransformCallback = (IAVTransformService.ITransformCallback) aLambdaS211S1100000_35.l1;
            C0SH1.LIZ(str, false, new C0SH4() { // from class: com.ss.android.ugc.aweme.external.ability.AVTransformServiceImpl$audio2wavebean$1$1
                @Override // X.C0SH4
                public final void LIZ(Object obj) {
                    C02SC.LIZ(new ALambdaS560S0200000_35(obj, iTransformCallback, (IAVTransformService.ITransformCallback<MusicWaveBean>) 46));
                }
            });
        } else {
            ((IAVTransformService.ITransformCallback) aLambdaS211S1100000_35.l1).finish(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS211S1100000_35 aLambdaS211S1100000_35) {
        NowSourceType nowSourceType;
        C1772090w6e c1772090w6e;
        DialogFragment dialogFragment = ((NowCameraPublishView) aLambdaS211S1100000_35.l1).D;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        NowCameraPublishView nowCameraPublishView = (NowCameraPublishView) aLambdaS211S1100000_35.l1;
        if (nowCameraPublishView.F && nowCameraPublishView.LJIIJ()) {
            ((NowCameraPublishView) aLambdaS211S1100000_35.l1).LIZIZ(aLambdaS211S1100000_35.s0);
        } else {
            NowCameraPublishView nowCameraPublishView2 = (NowCameraPublishView) aLambdaS211S1100000_35.l1;
            if (nowCameraPublishView2.G && nowCameraPublishView2.LJIIIZ()) {
                ((NowCameraPublishView) aLambdaS211S1100000_35.l1).LIZLLL(aLambdaS211S1100000_35.s0);
            } else {
                NowCameraPublishView nowCameraPublishView3 = (NowCameraPublishView) aLambdaS211S1100000_35.l1;
                NowPublishViewModel nowPublishViewModel = nowCameraPublishView3.f5243t;
                if (nowPublishViewModel != null && (c1772090w6e = nowPublishViewModel.f) != null) {
                    nowSourceType = c1772090w6e.LIZJ;
                } else {
                    nowSourceType = null;
                }
                nowCameraPublishView3.LIZ(nowSourceType);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS211S1100000_35 r4) {
        /*
            java.lang.Object r3 = r4.l1
            com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView r3 = (com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView) r3
            boolean r0 = r3.F
            r2 = 0
            if (r0 == 0) goto L35
            com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel r0 = r3.s
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage r1 = r0.d
        Lf:
            com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage r0 = com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage.NOTES_PUBLISH
            if (r1 != r0) goto L35
            boolean r0 = r3.G
            if (r0 == 0) goto L29
            boolean r0 = r3.LJIIIZ()
            if (r0 == 0) goto L29
            java.lang.Object r1 = r4.l1
            com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView r1 = (com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView) r1
            java.lang.String r0 = r4.s0
            r1.LIZLLL(r0)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            java.lang.Object r1 = r4.l1
            com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView r1 = (com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView) r1
            java.lang.String r0 = r4.s0
            r1.LIZIZ(r0)
            goto L26
        L33:
            r1 = r2
            goto Lf
        L35:
            com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel r0 = r3.f5243t
            if (r0 == 0) goto L3f
            X.0w6e r0 = r0.f
            if (r0 == 0) goto L3f
            com.bytedance.alligator.tools.now.camera.shoot.NowSourceType r2 = r0.LIZJ
        L3f:
            r3.LIZ(r2)
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS211S1100000_35.invoke$1(kotlin.jvm.internal.ALambdaS211S1100000_35):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS211S1100000_35(String str, PageInfoStack pageInfoStack, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = pageInfoStack;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS211S1100000_35(ImPublishView imPublishView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = imPublishView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS211S1100000_35(String str, String str2, IAVTransformService.ITransformCallback<MusicWaveBean> iTransformCallback) {
        super(0);
        this.$t = iTransformCallback;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS211S1100000_35(String str, C1758650vky c1758650vky, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1758650vky;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS211S1100000_35(String str, PageProp pageProp, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = pageProp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS211S1100000_35(String str, C1758640vkx c1758640vkx, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1758640vkx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS211S1100000_35(Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS211S1100000_35(NowCameraPublishView nowCameraPublishView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = nowCameraPublishView;
        this.s0 = str;
    }
}
