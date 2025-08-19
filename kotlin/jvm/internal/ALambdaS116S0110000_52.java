package kotlin.jvm.internal;

import X.C1430760nE7;
import X.C1487900oiH;
import X.C1I2B;
import X.C1I2C;
import X.C1IAV;
import X.C264100AGn;
import X.C756540TfF;
import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAudienceWidget;
import com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAudienceWidgetOpt;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.aweme.videoquality.processor2.EditStageAllSceneVideoSizeProcessor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public class ALambdaS116S0110000_52 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS116S0110000_52 aLambdaS116S0110000_52, Object obj) {
        if (((AnnouncementApi.SubscribeRequestResponse) ((C1430760nE7) obj).data).getResponseStatus() == 1) {
            ((AnnouncementHighlightAudienceWidgetOpt) aLambdaS116S0110000_52.l0).Ih(aLambdaS116S0110000_52.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS116S0110000_52 aLambdaS116S0110000_52, Object obj) {
        final C1I2B preStrategy = (C1I2B) obj;
        Intrinsics.checkNotNullParameter(preStrategy, "preStrategy");
        final C756540TfF c756540TfF = ((EditStageAllSceneVideoSizeProcessor) aLambdaS116S0110000_52.l0).LIZ;
        final boolean z = aLambdaS116S0110000_52.z1;
        return new C1I2C<C1IAV>(preStrategy, c756540TfF, z) { // from class: X.1IAb
            public final C756540TfF LIZIZ;
            public final boolean LIZJ;
            public final String LIZLLL;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZLLL;
            }

            @Override // X.C1I2C
            public final void LIZ(BaseVideoQualityParams baseVideoQualityParams) {
                C1IAV baseParams = (C1IAV) baseVideoQualityParams;
                Intrinsics.checkNotNullParameter(baseParams, "baseParams");
                baseParams.LIZLLL.setValue(baseParams, C1IAV.LJIIIIZZ[1], Integer.valueOf(this.LIZIZ.LIZ.getSourceVideoHeight(this.LIZJ)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(preStrategy);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SourceHeight:");
                sb.append(c756540TfF.LIZ.getClass().getSimpleName());
                String name = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(preStrategy, "strategy");
                Intrinsics.checkNotNullParameter(name, "name");
                this.LIZIZ = c756540TfF;
                this.LIZJ = z;
                this.LIZLLL = name;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS116S0110000_52 aLambdaS116S0110000_52, Object obj) {
        final C1I2B preStrategy = (C1I2B) obj;
        Intrinsics.checkNotNullParameter(preStrategy, "preStrategy");
        final C756540TfF c756540TfF = ((EditStageAllSceneVideoSizeProcessor) aLambdaS116S0110000_52.l0).LIZ;
        final boolean z = aLambdaS116S0110000_52.z1;
        return new C1I2C<C1IAV>(preStrategy, c756540TfF, z) { // from class: X.1IAc
            public final C756540TfF LIZIZ;
            public final boolean LIZJ;
            public final String LIZLLL;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZLLL;
            }

            @Override // X.C1I2C
            public final void LIZ(BaseVideoQualityParams baseVideoQualityParams) {
                C1IAV baseParams = (C1IAV) baseVideoQualityParams;
                Intrinsics.checkNotNullParameter(baseParams, "baseParams");
                baseParams.LIZJ.setValue(baseParams, C1IAV.LJIIIIZZ[0], Integer.valueOf(this.LIZIZ.LIZ.getSourceVideoWidth(this.LIZJ)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(preStrategy);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SourceWidth:");
                sb.append(c756540TfF.LIZ.getClass().getSimpleName());
                String name = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(preStrategy, "strategy");
                Intrinsics.checkNotNullParameter(name, "name");
                this.LIZIZ = c756540TfF;
                this.LIZJ = z;
                this.LIZLLL = name;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS116S0110000_52 aLambdaS116S0110000_52, Object obj) {
        if (((C1430760nE7) obj).statusCode == 0) {
            ((AnnouncementHighlightAudienceWidget) aLambdaS116S0110000_52.l0).Ih(!r1.v);
            final AnnouncementHighlightAudienceWidget announcementHighlightAudienceWidget = (AnnouncementHighlightAudienceWidget) aLambdaS116S0110000_52.l0;
            if (announcementHighlightAudienceWidget.v) {
                if (aLambdaS116S0110000_52.z1) {
                    TimonTransmit.android_view_View_postDelayed(announcementHighlightAudienceWidget.containerView, new Runnable() { // from class: X.1IDF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            announcementHighlightAudienceWidget.Hh();
                        }
                    }, 5000L);
                } else {
                    announcementHighlightAudienceWidget.Hh();
                }
                C1487900oiH.LJIIIZ(((AnnouncementHighlightAudienceWidget) aLambdaS116S0110000_52.l0).w);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS116S0110000_52 aLambdaS116S0110000_52, Object obj) {
        String string;
        if (((AnnouncementApi.SubscribeRequestResponse) ((C1430760nE7) obj).data).getResponseStatus() == 1) {
            AnnouncementHighlightAudienceWidget announcementHighlightAudienceWidget = (AnnouncementHighlightAudienceWidget) aLambdaS116S0110000_52.l0;
            announcementHighlightAudienceWidget.getClass();
            IAnnouncementService iAnnouncementService = (IAnnouncementService) ServiceManager.getService(IAnnouncementService.class);
            if (iAnnouncementService != null) {
                Context context = announcementHighlightAudienceWidget.context;
                C264100AGn c264100AGn = announcementHighlightAudienceWidget.w;
                if (c264100AGn == null || (string = Long.valueOf(c264100AGn.LJI).toString()) == null) {
                    string = "";
                }
                iAnnouncementService.removeAudienceAnnounceCalendar(context, string);
            }
            ((AnnouncementHighlightAudienceWidget) aLambdaS116S0110000_52.l0).Jh(aLambdaS116S0110000_52.z1);
            LiveAccessibilityHelper.LJIILL(((AnnouncementHighlightAudienceWidget) aLambdaS116S0110000_52.l0).context, "已取消预约");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS116S0110000_52 aLambdaS116S0110000_52, Object obj) {
        String string;
        if (((AnnouncementApi.SubscribeRequestResponse) ((C1430760nE7) obj).data).getResponseStatus() == 1) {
            AnnouncementHighlightAudienceWidgetOpt announcementHighlightAudienceWidgetOpt = (AnnouncementHighlightAudienceWidgetOpt) aLambdaS116S0110000_52.l0;
            announcementHighlightAudienceWidgetOpt.getClass();
            IAnnouncementService iAnnouncementService = (IAnnouncementService) ServiceManager.getService(IAnnouncementService.class);
            if (iAnnouncementService != null) {
                Context context = announcementHighlightAudienceWidgetOpt.context;
                C264100AGn c264100AGn = announcementHighlightAudienceWidgetOpt.w;
                if (c264100AGn == null || (string = Long.valueOf(c264100AGn.LJI).toString()) == null) {
                    string = "";
                }
                iAnnouncementService.removeAudienceAnnounceCalendar(context, string);
            }
            ((AnnouncementHighlightAudienceWidgetOpt) aLambdaS116S0110000_52.l0).Ih(aLambdaS116S0110000_52.z1);
            LiveAccessibilityHelper.LJIILL(((AnnouncementHighlightAudienceWidgetOpt) aLambdaS116S0110000_52.l0).context, "已取消预约");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0110000_52(EditStageAllSceneVideoSizeProcessor editStageAllSceneVideoSizeProcessor, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = editStageAllSceneVideoSizeProcessor;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0110000_52(AnnouncementHighlightAudienceWidgetOpt announcementHighlightAudienceWidgetOpt, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = announcementHighlightAudienceWidgetOpt;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0110000_52(AnnouncementHighlightAudienceWidget announcementHighlightAudienceWidget, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = announcementHighlightAudienceWidget;
        this.z1 = z;
    }
}
