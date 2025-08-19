package com.bytedance.android.livesdk.rank.model;

import X.C07WH;
import X.C264730AIy;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IssueCategoryFlexImpl extends FlexModelBase<IssueCategory> implements IssueCategory, C07WH {
    public final String category;
    public final List<String> issues;

    public IssueCategoryFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IssueCategory.class));
    }

    @Override // com.bytedance.android.livesdk.rank.model.IssueCategory
    public String getCategory() {
        FlexDataNode dataNode = getDataNode();
        IssueCategory.Companion.getClass();
        return (String) dataNode.get(C264730AIy.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.rank.model.IssueCategory
    public List<String> getIssues() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IssueCategory.Companion.getClass();
        return (List) dataNode.get(C264730AIy.LIZJ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IssueCategoryFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IssueCategory.Companion.getClass();
        dataNode.initWith(reader, C264730AIy.LIZLLL);
    }
}
