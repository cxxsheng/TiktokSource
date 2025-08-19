package com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base;

import android.app.Activity;
import android.net.Uri;
import com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class ContainerContext {
    public final Activity activity;
    public IContainerAbility container;
    public final String schema;
    public Uri ttPayAnnieQueryUri;

    public final Activity getActivity() {
        return this.activity;
    }

    public final IContainerAbility getContainer() {
        return this.container;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setContainer(IContainerAbility iContainerAbility) {
        this.container = iContainerAbility;
    }

    public final String getParamFromCJQuery(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Uri uri = this.ttPayAnnieQueryUri;
        if (uri != null) {
            return uri.getQueryParameter(key);
        }
        Uri uriBuild = new Uri.Builder().encodedQuery(CJSchemaExtensionKt.getQueryParameter(this.schema, "ttpay_annie_query")).build();
        this.ttPayAnnieQueryUri = uriBuild;
        if (uriBuild == null) {
            return null;
        }
        return uriBuild.getQueryParameter(key);
    }

    public ContainerContext(String schema, Activity activity) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.schema = schema;
        this.activity = activity;
    }
}
