package com.ss.android.ugc.aweme.services.external;

import X.C0TAY;
import X.C0TID;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.duet.CheckDuetReactPermissionResponse;
import java.util.List;

/* loaded from: classes11.dex */
public interface IPrivacyConfig {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
    }

    public interface IPermissionModule {
        public static final Companion Companion = Companion.$$INSTANCE;

        public static final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        }

        boolean isEnablePublishExclusionExperiment();

        void onSaveInstanceState(Bundle bundle);

        void receivePermissionResult(Intent intent);

        void restoreSavedInstanceState(Bundle bundle);

        void setOnPermissionSetListener(C0TID c0tid);

        void setupByActivity(C0TAY c0tay);

        void setupByActivity(C0TAY c0tay, String str, boolean z, Aweme aweme);
    }

    public interface IPermissionSettingItem {
        View asView();

        AppCompatTextView getPrivateHint();

        ImageView getPrivateIcon();

        void setAllowRecommend(int i);

        void setFromChangePrivacy(boolean z);

        void setPermission(int i, List<? extends User> list, int i2);

        void setPermission(int i, boolean z, String str);
    }

    CheckDuetReactPermissionResponse checkDuetReactPermission(String str, int i);

    IPermissionModule createPermissionModule(Activity activity, IPermissionSettingItem iPermissionSettingItem, int i);

    IPermissionSettingItem createPermissionSettingItem(Context context);

    void showPermissionDialog(Context context, int i, int i2, int i3);

    boolean showPermissionDialogWithStatus(Context context, int i, int i2, int i3, boolean z);
}
