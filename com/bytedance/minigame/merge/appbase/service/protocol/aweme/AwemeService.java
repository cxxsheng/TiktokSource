package com.bytedance.minigame.merge.appbase.service.protocol.aweme;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.byted.mgl.merge.service.api.aweme.AwemeHomePageCaptionListener;
import com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback;
import com.byted.mgl.merge.service.api.aweme.FollowDesignateAwemeUserCallback;
import com.byted.mgl.merge.service.api.aweme.OnProfileCardOpenCallback;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AwemeService extends ContextService<BdpAppContext> {
    public abstract void checkFollowAwemeState(String str, String str2, FollowAwemeCallback followAwemeCallback);

    public abstract void followDesignateAwemeUser(Activity activity, String str, FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback);

    public abstract void getFollowAwemeModel(AwemeCallback awemeCallback);

    public abstract boolean hasAwemeDepend();

    public abstract boolean hasLogin();

    public abstract void openAwemeUserProfile(Activity activity, String str, String str2, boolean z, FollowAwemeCallback followAwemeCallback);

    public abstract void openCardProfilePanel(Activity activity, String str, String str2, OnProfileCardOpenCallback onProfileCardOpenCallback);

    public abstract void showIncentiveCard(FragmentActivity fragmentActivity, AwemeIncentiveCardCallback awemeIncentiveCardCallback);

    public abstract void tryShowEntranceCaption(String str, AwemeHomePageCaptionListener awemeHomePageCaptionListener);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
