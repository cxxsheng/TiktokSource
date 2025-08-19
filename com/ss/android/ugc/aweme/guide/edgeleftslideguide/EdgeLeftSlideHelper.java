package com.ss.android.ugc.aweme.guide.edgeleftslideguide;

import X.C19WV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishAweme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

/* loaded from: classes40.dex */
public final class EdgeLeftSlideHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Function0 function0, boolean z) {
        C19WV mPFScrollMonitorAbility;
        if (z && (mPFScrollMonitorAbility = EzHomePage.INSTANCE.getMPFScrollMonitorAbility()) != null) {
            mPFScrollMonitorAbility.Fb0((String) function0.invoke());
        }
    }

    public static boolean LIZ(BaseListFragmentPanel baseListFragmentPanel, boolean z) {
        final boolean z2;
        final boolean z3;
        final boolean z4;
        if (baseListFragmentPanel == null) {
            return false;
        }
        if (baseListFragmentPanel.isSkylightShowing()) {
            LIZIZ(AFLambdaS342S0000000_44.get$arr$(586), z);
            return false;
        }
        Aweme currentAweme = baseListFragmentPanel.getCurrentAweme();
        if (currentAweme == null) {
            LIZIZ(AFLambdaS342S0000000_44.get$arr$(587), z);
            return false;
        }
        if (currentAweme.getAuthor() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (currentAweme.feedEventCardInfo != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentAweme.getAwemeType() == 4021) {
            z4 = true;
        } else {
            z4 = false;
        }
        AlienCardTemplateManager.LIZ.getClass();
        final boolean zLIZ = AlienCardTemplateManager.LIZ(currentAweme);
        if ((!z2 || z3) && !zLIZ && !z4) {
            LIZIZ(new Function0<String>() { // from class: com.ss.android.ugc.aweme.guide.edgeleftslideguide.EdgeLeftSlideHelper$canSlideToProfile$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ILeftSlideToProfile#canSlideToProfile:false intercept by awemeHasProfile:");
                    sb.append(z2);
                    sb.append(" isCardView:");
                    sb.append(z3);
                    sb.append(" alienCardCanLeft:");
                    sb.append(zLIZ);
                    sb.append(" isMateMultiCard:");
                    sb.append(z4);
                    return StringBuilderCache.release(sb);
                }
            }, z);
            return false;
        }
        if (currentAweme instanceof PublishAweme) {
            LIZIZ(AFLambdaS342S0000000_44.get$arr$(588), z);
            return false;
        }
        DialogShowingManager mDialogShowingManager = baseListFragmentPanel.getMDialogShowingManager();
        if (mDialogShowingManager == null) {
            return false;
        }
        if (mDialogShowingManager.isCommentPanelShowing(true)) {
            LIZIZ(AFLambdaS342S0000000_44.get$arr$(589), z);
            return false;
        }
        if (mDialogShowingManager.isSharePanelShowing(true)) {
            LIZIZ(AFLambdaS342S0000000_44.get$arr$(590), z);
            return false;
        }
        if (!mDialogShowingManager.isLongPressLayerShowing(true)) {
            return true;
        }
        LIZIZ(AFLambdaS342S0000000_44.get$arr$(591), z);
        return false;
    }
}
