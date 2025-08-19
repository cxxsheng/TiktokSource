package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class IDAVDBManager {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public VecVecString GetData(VecPairStringString vecPairStringString) {
        return new VecVecString(CKResourceJniJNI.IDAVDBManager_GetData__SWIG_9(this.swigCPtr, this, VecPairStringString.getCPtr(vecPairStringString), vecPairStringString), true);
    }

    public boolean Close() {
        return CKResourceJniJNI.IDAVDBManager_Close(this.swigCPtr, this);
    }

    public boolean Open() {
        return CKResourceJniJNI.IDAVDBManager_Open(this.swigCPtr, this);
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public VecVecString GetAllData() {
        return new VecVecString(CKResourceJniJNI.IDAVDBManager_GetAllData__SWIG_1(this.swigCPtr, this), true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        CKResourceJniJNI.IDAVDBManager_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        CKResourceJniJNI.IDAVDBManager_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_IDAVDBManager(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(IDAVDBManager iDAVDBManager) {
        if (iDAVDBManager == null) {
            return 0L;
        }
        return iDAVDBManager.swigCPtr;
    }

    public void InitConfig(String str) {
        CKResourceJniJNI.IDAVDBManager_InitConfig(this.swigCPtr, this, str);
    }

    public boolean RemoveData(String str) {
        return CKResourceJniJNI.IDAVDBManager_RemoveData__SWIG_1(this.swigCPtr, this, str);
    }

    public IDAVDBManager(String str) {
        this(CKResourceJniJNI.new_IDAVDBManager(str), true);
        CKResourceJniJNI.IDAVDBManager_director_connect(this, this.swigCPtr, true, true);
    }

    public VecString GetDatas(String str) {
        return new VecString(CKResourceJniJNI.IDAVDBManager_GetDatas__SWIG_1(this.swigCPtr, this, str), true);
    }

    public boolean CreateTable(VecString vecString) {
        return CKResourceJniJNI.IDAVDBManager_CreateTable__SWIG_1(this.swigCPtr, this, VecString.getCPtr(vecString), vecString);
    }

    public VecVecString GetAllData(String str) {
        return new VecVecString(CKResourceJniJNI.IDAVDBManager_GetAllData__SWIG_0(this.swigCPtr, this, str), true);
    }

    public VecVecString GetData(PairStringString pairStringString) {
        return new VecVecString(CKResourceJniJNI.IDAVDBManager_GetData__SWIG_6(this.swigCPtr, this, PairStringString.getCPtr(pairStringString), pairStringString), true);
    }

    public IDAVDBManager(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public String GetData(String str, String str2) {
        return CKResourceJniJNI.IDAVDBManager_GetData__SWIG_1(this.swigCPtr, this, str, str2);
    }

    public boolean CreateTable(VecString vecString, String str) {
        return CKResourceJniJNI.IDAVDBManager_CreateTable__SWIG_0(this.swigCPtr, this, VecString.getCPtr(vecString), vecString, str);
    }

    public boolean InsertData(String str, VecPairStringString vecPairStringString) {
        return CKResourceJniJNI.IDAVDBManager_InsertData__SWIG_3(this.swigCPtr, this, str, VecPairStringString.getCPtr(vecPairStringString), vecPairStringString);
    }

    public boolean RemoveData(String str, String str2) {
        return CKResourceJniJNI.IDAVDBManager_RemoveData__SWIG_0(this.swigCPtr, this, str, str2);
    }

    public boolean UpdateData(String str, VecPairStringString vecPairStringString) {
        return CKResourceJniJNI.IDAVDBManager_UpdateData__SWIG_1(this.swigCPtr, this, str, VecPairStringString.getCPtr(vecPairStringString), vecPairStringString);
    }

    public VecVecString GetData(VecPairStringString vecPairStringString, boolean z) {
        return new VecVecString(CKResourceJniJNI.IDAVDBManager_GetData__SWIG_8(this.swigCPtr, this, VecPairStringString.getCPtr(vecPairStringString), vecPairStringString, z), true);
    }

    public VecString GetDatas(String str, String str2) {
        return new VecString(CKResourceJniJNI.IDAVDBManager_GetDatas__SWIG_0(this.swigCPtr, this, str, str2), true);
    }

    public boolean InsertData(String str, VecString vecString) {
        return CKResourceJniJNI.IDAVDBManager_InsertData__SWIG_1(this.swigCPtr, this, str, VecString.getCPtr(vecString), vecString);
    }

    public boolean UpdateData(String str, VecString vecString) {
        return CKResourceJniJNI.IDAVDBManager_UpdateData__SWIG_3(this.swigCPtr, this, str, VecString.getCPtr(vecString), vecString);
    }

    public VecVecString GetData(PairStringString pairStringString, boolean z) {
        return new VecVecString(CKResourceJniJNI.IDAVDBManager_GetData__SWIG_5(this.swigCPtr, this, PairStringString.getCPtr(pairStringString), pairStringString, z), true);
    }

    public VecString GetData(PairStringString pairStringString, String str) {
        return new VecString(CKResourceJniJNI.IDAVDBManager_GetData__SWIG_3(this.swigCPtr, this, PairStringString.getCPtr(pairStringString), pairStringString, str), true);
    }

    public String GetData(String str, String str2, String str3) {
        return CKResourceJniJNI.IDAVDBManager_GetData__SWIG_0(this.swigCPtr, this, str, str2, str3);
    }

    public VecVecString GetDataByRange(String str, String str2, String str3) {
        return new VecVecString(CKResourceJniJNI.IDAVDBManager_GetDataByRange__SWIG_3(this.swigCPtr, this, str, str2, str3), true);
    }

    public boolean InsertData(String str, VecString vecString, String str2) {
        return CKResourceJniJNI.IDAVDBManager_InsertData__SWIG_0(this.swigCPtr, this, str, VecString.getCPtr(vecString), vecString, str2);
    }

    public boolean UpdateData(String str, VecString vecString, String str2) {
        return CKResourceJniJNI.IDAVDBManager_UpdateData__SWIG_2(this.swigCPtr, this, str, VecString.getCPtr(vecString), vecString, str2);
    }

    public boolean InsertData(String str, VecPairStringString vecPairStringString, String str2) {
        return CKResourceJniJNI.IDAVDBManager_InsertData__SWIG_2(this.swigCPtr, this, str, VecPairStringString.getCPtr(vecPairStringString), vecPairStringString, str2);
    }

    public boolean UpdateData(String str, VecPairStringString vecPairStringString, String str2) {
        return CKResourceJniJNI.IDAVDBManager_UpdateData__SWIG_0(this.swigCPtr, this, str, VecPairStringString.getCPtr(vecPairStringString), vecPairStringString, str2);
    }

    public VecVecString GetData(VecPairStringString vecPairStringString, boolean z, String str) {
        return new VecVecString(CKResourceJniJNI.IDAVDBManager_GetData__SWIG_7(this.swigCPtr, this, VecPairStringString.getCPtr(vecPairStringString), vecPairStringString, z, str), true);
    }

    public VecVecString GetData(PairStringString pairStringString, boolean z, String str) {
        return new VecVecString(CKResourceJniJNI.IDAVDBManager_GetData__SWIG_4(this.swigCPtr, this, PairStringString.getCPtr(pairStringString), pairStringString, z, str), true);
    }

    public VecString GetData(PairStringString pairStringString, String str, String str2) {
        return new VecString(CKResourceJniJNI.IDAVDBManager_GetData__SWIG_2(this.swigCPtr, this, PairStringString.getCPtr(pairStringString), pairStringString, str, str2), true);
    }

    public VecVecString GetDataByRange(String str, String str2, String str3, VecPairStringString vecPairStringString) {
        return new VecVecString(CKResourceJniJNI.IDAVDBManager_GetDataByRange__SWIG_2(this.swigCPtr, this, str, str2, str3, VecPairStringString.getCPtr(vecPairStringString), vecPairStringString), true);
    }

    public VecVecString GetDataByRange(String str, String str2, String str3, VecPairStringString vecPairStringString, boolean z) {
        return new VecVecString(CKResourceJniJNI.IDAVDBManager_GetDataByRange__SWIG_1(this.swigCPtr, this, str, str2, str3, VecPairStringString.getCPtr(vecPairStringString), vecPairStringString, z), true);
    }

    public VecVecString GetDataByRange(String str, String str2, String str3, VecPairStringString vecPairStringString, boolean z, String str4) {
        return new VecVecString(CKResourceJniJNI.IDAVDBManager_GetDataByRange__SWIG_0(this.swigCPtr, this, str, str2, str3, VecPairStringString.getCPtr(vecPairStringString), vecPairStringString, z, str4), true);
    }
}
