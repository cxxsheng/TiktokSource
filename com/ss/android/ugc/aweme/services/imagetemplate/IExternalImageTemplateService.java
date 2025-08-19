package com.ss.android.ugc.aweme.services.imagetemplate;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes5.dex */
public interface IExternalImageTemplateService {

    public interface TemplateTaskCallback {
        void onComplete(String str, boolean z);
    }

    void applyTemplateToImageWithEditConfig(TemplateEditConfig templateEditConfig, TemplateTaskCallback templateTaskCallback);

    void applyTemplateToImageWithOriginImagePath(TemplateDataItem templateDataItem, String str, TemplateTaskCallback templateTaskCallback);

    boolean enableImageTemplateAnchor();

    boolean enableImageTemplateAnchorInAllPlace();

    boolean enableImageTemplateV2();

    Object parallelLoadTemplateResources(TemplateDataItem templateDataItem, long j, Continuation<? super String> continuation);

    Object preLoadTemplateResources(String str, long j, TemplateTaskCallback templateTaskCallback, Continuation<? super Unit> continuation);

    public static final class DefaultImpls {
        public static /* synthetic */ Object parallelLoadTemplateResources$default(IExternalImageTemplateService iExternalImageTemplateService, TemplateDataItem templateDataItem, long j, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    j = 8000;
                }
                return iExternalImageTemplateService.parallelLoadTemplateResources(templateDataItem, j, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parallelLoadTemplateResources");
        }
    }
}
