package com.bytedance.minigame.merge.appbase.service.protocol.media;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class DocumentService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public static final int CAUSE_NO_SUCH_FILE = 1;
    public static final int CAUSE_FILE_PERMISSION_DENIED = 2;
    public static final int CAUSE_INTERNAL_ERROR = 3;
    public static final int CAUSE_FORMAT_NOT_SUPPORT = 4;
    public static final int CAUSE_NATIVE_EXCEPTION = 5;
    public static final int CAUSE_FEATURE_NOT_SUPPORT = 6;

    /* loaded from: classes4.dex */
    public interface ResultLessCallback {
        void onFailed(int i, String str);

        void onSucceed();
    }

    public abstract void openDocument(String str, String str2, String str3, ResultLessCallback resultLessCallback);

    public static final class Companion {
        public final int getCAUSE_FEATURE_NOT_SUPPORT() {
            return DocumentService.CAUSE_FEATURE_NOT_SUPPORT;
        }

        public final int getCAUSE_FILE_PERMISSION_DENIED() {
            return DocumentService.CAUSE_FILE_PERMISSION_DENIED;
        }

        public final int getCAUSE_FORMAT_NOT_SUPPORT() {
            return DocumentService.CAUSE_FORMAT_NOT_SUPPORT;
        }

        public final int getCAUSE_INTERNAL_ERROR() {
            return DocumentService.CAUSE_INTERNAL_ERROR;
        }

        public final int getCAUSE_NATIVE_EXCEPTION() {
            return DocumentService.CAUSE_NATIVE_EXCEPTION;
        }

        public final int getCAUSE_NO_SUCH_FILE() {
            return DocumentService.CAUSE_NO_SUCH_FILE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
