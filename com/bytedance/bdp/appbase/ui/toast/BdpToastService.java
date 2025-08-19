package com.bytedance.bdp.appbase.ui.toast;

import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class BdpToastService extends ContextService<BdpAppContext> {

    public interface CreateToastCallback {

        /* loaded from: classes4.dex */
        public static final class DefaultImpls {
            public static void onSucceed(CreateToastCallback createToastCallback, BdpToast toast) {
                Intrinsics.checkNotNullParameter(toast, "toast");
            }
        }

        void onFailed(String str);

        void onSucceed();

        void onSucceed(BdpToast bdpToast);
    }

    public abstract void makeText(Activity activity, CharSequence charSequence, long j, String str, String str2, CreateToastCallback createToastCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpToastService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
