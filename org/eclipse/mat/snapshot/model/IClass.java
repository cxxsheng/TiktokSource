package org.eclipse.mat.snapshot.model;

import java.util.List;
import org.eclipse.mat.util.IProgressListener;

/* loaded from: classes49.dex */
public interface IClass extends IObject {
    boolean doesExtend(String str);

    List<IClass> getAllSubclasses();

    long getClassLoaderAddress();

    int getClassLoaderId();

    List<FieldDescriptor> getFieldDescriptors();

    int getHeapSizePerInstance();

    String getName();

    int getNumberOfObjects();

    int[] getObjectIds();

    long getRetainedHeapSizeOfObjects(boolean z, boolean z2, IProgressListener iProgressListener);

    List<Field> getStaticFields();

    List<IClass> getSubclasses();

    IClass getSuperClass();

    int getSuperClassId();

    boolean hasSuperClass();

    boolean isArrayType();
}
