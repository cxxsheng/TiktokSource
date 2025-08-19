package com.ss.android.ugc.aweme.utils;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;

/* loaded from: classes38.dex */
public interface AnchorChecker {

    /* loaded from: classes11.dex */
    public static abstract class ExtraData {

        public static final class PoiData extends ExtraData {
            public final String LIZ;
            public final Integer LIZIZ;

            public final Integer getCommerceIntention() {
                return this.LIZIZ;
            }

            public final String getPoiId() {
                return this.LIZ;
            }

            public PoiData(String str, Integer num) {
                this.LIZ = str;
                this.LIZIZ = num;
            }
        }
    }

    public interface OnCheckStateListener {
        void onChecked(CheckState checkState);
    }

    void LIZ(AnchorTransData anchorTransData, ExtraData extraData, OnCheckStateListener onCheckStateListener);

    void LIZIZ(LifecycleOwner lifecycleOwner, Observer<CheckState> observer);

    void cancelNowCheck();

    AnchorTransData getCheckingAnchor();

    boolean isCheckSuccess();

    boolean isChecking();

    public static abstract class CheckState {
        public final AnchorTransData LIZ;

        public /* synthetic */ CheckState(AnchorTransData anchorTransData, int i) {
            this(anchorTransData);
        }

        public final AnchorTransData getAnchorData() {
            return this.LIZ;
        }

        /* loaded from: classes48.dex */
        public static final class Cancel extends CheckState {
            public Cancel(AnchorTransData anchorTransData) {
                super(anchorTransData, 0);
            }
        }

        public static final class Checking extends CheckState {
            public Checking(AnchorTransData anchorTransData) {
                super(anchorTransData, 0);
            }
        }

        /* loaded from: classes48.dex */
        public static final class Fail extends CheckState {
            public Fail(AnchorTransData anchorTransData) {
                super(anchorTransData, 0);
            }
        }

        /* loaded from: classes48.dex */
        public static final class Success extends CheckState {
            public Success(AnchorTransData anchorTransData) {
                super(anchorTransData, 0);
            }
        }

        public CheckState(AnchorTransData anchorTransData) {
            this.LIZ = anchorTransData;
        }
    }
}
