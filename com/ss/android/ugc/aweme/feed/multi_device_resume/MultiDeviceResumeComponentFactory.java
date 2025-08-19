package com.ss.android.ugc.aweme.feed.multi_device_resume;

import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.data.MultiDeviceResumeManager;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class MultiDeviceResumeComponentFactory implements IBaseListFragmentComponentFactory {
    public static volatile MultiDeviceResumeComponentFactory a;

    public static MultiDeviceResumeComponentFactory LJJIIJ() {
        if (a == null) {
            synchronized (MultiDeviceResumeComponentFactory.class) {
                if (a == null) {
                    a = new MultiDeviceResumeComponentFactory();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new MultiDeviceResumeComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) throws JSONException {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enable_v1", MultiDeviceResumeExperiment.LIZJ().LIZIZ());
        jSONObject.put("enable_v2", MultiDeviceResumeNewExperiment.LIZIZ() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_function_enable", jSONObject, "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "recordContinuedEnable", "()V", "0");
        return MultiDeviceResumeManager.LIZ(feedParam.getEventType());
    }
}
