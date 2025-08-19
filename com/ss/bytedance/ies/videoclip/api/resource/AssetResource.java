package com.ss.bytedance.ies.videoclip.api.resource;

import com.ss.bytedance.ies.videoclip.api.resource.IResource;
import com.ss.bytedance.ies.videoclip.base.CGSize;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import com.ss.bytedance.ies.videoclip.base.CMTimeRange;

/* loaded from: classes8.dex */
public final class AssetResource implements IResource {
    public final int type;
    public final String url;

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public CMTimeRange getSourceTimeRange() {
        return IResource.DefaultImpls.getSourceTimeRange(this);
    }

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public IResource clone() {
        return new AssetResource(this.url, this.type);
    }

    public AssetResource(String str, int i) {
        this.url = str;
        this.type = i;
    }

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public ResourceBitmap imageAtTime(CMTime cMTime, CGSize cGSize) {
        return IResource.DefaultImpls.imageAtTime(this, cMTime, cGSize);
    }
}
