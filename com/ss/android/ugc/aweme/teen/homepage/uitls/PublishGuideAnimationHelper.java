package com.ss.android.ugc.aweme.teen.homepage.uitls;

import X.C1307540k1N;
import X.C515480K3j;
import X.C515490K3k;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.teen.base.utils.TeenPopoverConfigure;
import com.ss.android.ugc.aweme.teen.base.utils.TeenPopoverHelper;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationSettings;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PublishGuideAnimationHelper {
    public final C1307540k1N LIZ;
    public final FragmentActivity LIZIZ;
    public List<Long> LIZJ;
    public C515480K3j LIZLLL;
    public TeenPopoverHelper LJ;

    public final void LIZIZ() {
        C515480K3j c515480K3j;
        if (!TeenCreationSettings.INSTANCE.isCreationEnable()) {
            return;
        }
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            c515480K3j = C515490K3k.LIZ;
            C515480K3j c515480K3j2 = (C515480K3j) settingsManager.getValueSafely("teen_publish_guide_config", C515480K3j.class, c515480K3j);
            if (c515480K3j2 != null) {
                c515480K3j = c515480K3j2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.set1.tee32", "g", "java/lang/Exception", ProfileManager.VERSION);
            c515480K3j = C515490K3k.LIZ;
        }
        this.LIZLLL = c515480K3j;
        List<Long> listLIZ = c515480K3j.LIZ();
        if (listLIZ != null && (!listLIZ.isEmpty())) {
            this.LIZJ = listLIZ;
        }
        final long jLIZ = LIZ(true);
        if (Keva.getRepo("publish_popover_repo").getLong("show_nature_scan_popover_time", -1L) == -1) {
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.teen.homepage.uitls.PublishGuideAnimationHelper$init$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Keva.getRepo("publish_popover_repo").storeLong("show_nature_scan_popover_time", jLIZ);
                    return Unit.INSTANCE;
                }
            };
            String string = this.LIZIZ.getString(R.string.__res_0x7f1189f6);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int iDip2Px = (int) UIUtils.dip2Px(this.LIZIZ, 4.0f);
            TeenPopoverConfigure.Builder builder = new TeenPopoverConfigure.Builder();
            builder.LIZ = this.LIZIZ;
            builder.LIZIZ = this.LIZ;
            builder.LJI = string;
            builder.LIZJ = 48;
            builder.LJ = -iDip2Px;
            builder.LJIIL = function0;
            TeenPopoverHelper teenPopoverHelper = new TeenPopoverHelper(new TeenPopoverConfigure(builder), LivePhotoEditExperiments.DEFAULT);
            teenPopoverHelper.LIZ(PageSessionHandleDelay.DEFAULT);
            this.LJ = teenPopoverHelper;
        }
    }

    public final long LIZ(boolean z) {
        long jCurrentTimeMillis;
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        if (this.LIZLLL.LIZIZ()) {
            jCurrentTimeMillis = ComplianceServiceProvider.teenModeService().getServerTime();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        calendar.setTimeInMillis(jCurrentTimeMillis);
        if (z) {
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
        }
        return calendar.getTimeInMillis();
    }

    public PublishGuideAnimationHelper(C1307540k1N tab, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = tab;
        this.LIZIZ = activity;
        this.LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{86400000L, 259200000L, 604800000L, 1209600000L, 2592000000L});
        this.LIZLLL = C515490K3k.LIZ;
    }
}
