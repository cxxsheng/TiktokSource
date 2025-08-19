package com.ss.android.ugc.aweme.services.video;

import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.disposables.Disposable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface ISyncToBeautyMeService {
    boolean canSyncToBeautyMe(Aweme aweme);

    void refreshBeautyMeAccountStatus();

    Disposable syncToBeautyMe(Activity activity, Aweme aweme, MobParams mobParams);

    public static final class MobParams {
        public final String enterFrom;
        public final String enterMethod;

        private Object[] getObjects() {
            return new Object[]{this.enterMethod, this.enterFrom};
        }

        public final MobParams copy(String enterMethod, String enterFrom) {
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            return new MobParams(enterMethod, enterFrom);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof MobParams) {
                return CheckNpe.checkEqual(((MobParams) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ISyncToBeautyMeService$MobParams:%s,%s", getObjects());
        }

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public final String getEnterMethod() {
            return this.enterMethod;
        }

        public MobParams() {
            this("", "");
        }

        public MobParams(String enterMethod, String enterFrom) {
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            this.enterMethod = enterMethod;
            this.enterFrom = enterFrom;
        }
    }
}
