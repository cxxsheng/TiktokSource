package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class PrePublishTaskError extends Error {

    public static final class EditPagePrePublishRulesCheckError extends PrePublishTaskError {
        public final String reason;

        public final String getReason() {
            return this.reason;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public EditPagePrePublishRulesCheckError(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EditPagePrePublishRulesCheckError(");
            sb.append(reason);
            sb.append(')');
            super(StringBuilderCache.release(sb));
            this.reason = reason;
        }
    }

    public static final class BlockModifyCreationDataError extends PrePublishTaskError {
        public static final BlockModifyCreationDataError INSTANCE = new BlockModifyCreationDataError();

        public BlockModifyCreationDataError() {
            super("BlockModifyCreationDataError");
        }
    }

    public static final class BlockStartError extends PrePublishTaskError {
        public static final BlockStartError INSTANCE = new BlockStartError();

        public BlockStartError() {
            super("BlockStartError");
        }
    }

    public static final class EditPagePrePublishBlackListCheckError extends PrePublishTaskError {
        public static final EditPagePrePublishBlackListCheckError INSTANCE = new EditPagePrePublishBlackListCheckError();

        public EditPagePrePublishBlackListCheckError() {
            super("EditPagePrePublishBlackListCheckError");
        }
    }

    public static final class OtherPrePublishTaskCheckError extends PrePublishTaskError {
        public static final OtherPrePublishTaskCheckError INSTANCE = new OtherPrePublishTaskCheckError();

        public OtherPrePublishTaskCheckError() {
            super("OtherPrePublishTaskCheckError");
        }
    }

    public static final class PreCheckError extends PrePublishTaskError {
        public static final PreCheckError INSTANCE = new PreCheckError();

        public PreCheckError() {
            super("PreCheckError");
        }
    }

    public static final class PublishTypeError extends PrePublishTaskError {
        public static final PublishTypeError INSTANCE = new PublishTypeError();

        public PublishTypeError() {
            super("PublishTypeError");
        }
    }

    public static final class SaveDraftError extends PrePublishTaskError {
        public static final SaveDraftError INSTANCE = new SaveDraftError();

        public SaveDraftError() {
            super("SaveDraftError");
        }
    }

    public static final class UnSupportBusinessTypeCheckError extends PrePublishTaskError {
        public static final UnSupportBusinessTypeCheckError INSTANCE = new UnSupportBusinessTypeCheckError();

        public UnSupportBusinessTypeCheckError() {
            super("UnSupportBusinessTypeCheckError");
        }
    }

    public PrePublishTaskError(String str) {
        super(str);
    }
}
