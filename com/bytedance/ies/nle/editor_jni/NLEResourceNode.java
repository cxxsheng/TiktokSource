package com.bytedance.ies.nle.editor_jni;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLEResourceNode extends NLENode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLEResourceNode() {
        this(NLEEditorJniJNI.new_NLEResourceNode(), true);
    }

    public final String LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("EffectId");
        }
        return NLEEditorJniJNI.NLEResourceNode_old_getEffectId(this.swigCPtr, this);
    }

    public final long LIZJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("Height");
        }
        return NLEEditorJniJNI.NLEResourceNode_old_getHeight(this.swigCPtr, this);
    }

    public final String LJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("ResourceFile");
        }
        return NLEEditorJniJNI.NLEResourceNode_old_getResourceFile(this.swigCPtr, this);
    }

    public final String LJFF() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("ResourceId");
        }
        return NLEEditorJniJNI.NLEResourceNode_old_getResourceId(this.swigCPtr, this);
    }

    public final String LJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("ResourceName");
        }
        return NLEEditorJniJNI.NLEResourceNode_old_getResourceName(this.swigCPtr, this);
    }

    public final long LJIIIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("Width");
        }
        return NLEEditorJniJNI.NLEResourceNode_old_getWidth(this.swigCPtr, this);
    }

    public final boolean LJIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("ResourceFile");
        }
        return NLEEditorJniJNI.NLEResourceNode_old_hasResourceFile(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public NLENode mo416clone() {
        long jNLEResourceNode_clone = NLEEditorJniJNI.NLEResourceNode_clone(this.swigCPtr, this);
        if (jNLEResourceNode_clone == 0) {
            return null;
        }
        return new NLENode(jNLEResourceNode_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLEResourceNode(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final long getDuration() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyLong("Duration");
        }
        return NLEEditorJniJNI.NLEResourceNode_old_getDuration(this.swigCPtr, this);
    }

    public final NLEImageResourceType LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return NLEImageResourceType.swigToEnum(getEnumProperty("NLEImageResourceType"));
        }
        return NLEImageResourceType.swigToEnum(NLEEditorJniJNI.NLEResourceNode_old_getNLEImageResourceType(this.swigCPtr, this));
    }

    public final NLEResTag LJII() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return NLEResTag.swigToEnum(getEnumProperty("ResourceTag"));
        }
        return NLEResTag.swigToEnum(NLEEditorJniJNI.NLEResourceNode_old_getResourceTag(this.swigCPtr, this));
    }

    public final NLEResType LJIIIIZZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return NLEResType.swigToEnum(getEnumProperty("ResourceType"));
        }
        return NLEResType.swigToEnum(NLEEditorJniJNI.NLEResourceNode_old_getResourceType(this.swigCPtr, this));
    }

    public static long LIZ(NLEResourceNode nLEResourceNode) {
        if (nLEResourceNode == null) {
            return 0L;
        }
        return nLEResourceNode.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJIIJJI(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyLong("Duration", j);
        } else {
            NLEEditorJniJNI.NLEResourceNode_old_setDuration(this.swigCPtr, this, j);
        }
    }

    public final void LJIIL(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("EffectId", str);
        } else {
            NLEEditorJniJNI.NLEResourceNode_old_setEffectId(this.swigCPtr, this, str);
        }
    }

    public final void LJIILIIL(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("Height", j);
        } else {
            NLEEditorJniJNI.NLEResourceNode_old_setHeight(this.swigCPtr, this, j);
        }
    }

    public final void LJIILL(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("ResourceId", str);
        } else {
            NLEEditorJniJNI.NLEResourceNode_old_setResourceId(this.swigCPtr, this, str);
        }
    }

    public final void LJIILLIIL(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("ResourceName", str);
        } else {
            NLEEditorJniJNI.NLEResourceNode_old_setResourceName(this.swigCPtr, this, str);
        }
    }

    public final void LJIJI(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("Width", j);
        } else {
            NLEEditorJniJNI.NLEResourceNode_old_setWidth(this.swigCPtr, this, j);
        }
    }

    public final void LJIIZILJ(NLEResTag nLEResTag) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setEnumProperty("ResourceTag", nLEResTag.swigValue());
        } else {
            NLEEditorJniJNI.NLEResourceNode_old_setResourceTag(this.swigCPtr, this, nLEResTag.swigValue());
        }
    }

    public final void LJIJ(NLEResType nLEResType) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setEnumProperty("ResourceType", nLEResType.swigValue());
        } else {
            NLEEditorJniJNI.NLEResourceNode_old_setResourceType(this.swigCPtr, this, nLEResType.swigValue());
        }
    }

    public final void LJIILJJIL(String str) {
        if (TextUtils.isEmpty(str)) {
            IExternalService.Companion companion = IExternalService.Companion;
            if (companion.getOrDefault().abTestService().fixResourcePathIsNullOptimized()) {
                companion.getOrDefault().infoService().lancetService().fixResourcePathIsNullOptimized(str, this);
            }
        }
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("ResourceFile", str);
        } else {
            NLEEditorJniJNI.NLEResourceNode_old_setResourceFile(this.swigCPtr, this, str);
        }
    }

    public NLEResourceNode(long j, boolean z) {
        super(NLEEditorJniJNI.NLEResourceNode_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
